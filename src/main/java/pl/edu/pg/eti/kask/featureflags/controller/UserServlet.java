package pl.edu.pg.eti.kask.featureflags.controller;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pl.edu.pg.eti.kask.featureflags.dto.GetUserResponse;
import pl.edu.pg.eti.kask.featureflags.dto.GetUsersResponse;
import pl.edu.pg.eti.kask.featureflags.exception.AlreadyExistsException;
import pl.edu.pg.eti.kask.featureflags.exception.InvalidDataException;
import pl.edu.pg.eti.kask.featureflags.exception.NotFoundException;
import pl.edu.pg.eti.kask.featureflags.service.AvatarService;
import pl.edu.pg.eti.kask.featureflags.service.UserService;

import java.io.IOException;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * HTTP controller for users and their avatars. Only translates between HTTP and the services: parses the URL, checks
 * headers, picks status codes, and serializes responses.
 *
 * <pre>
 * GET    /api/users                  list users (JSON)
 * GET    /api/users/{id}             one user (JSON)
 * GET    /api/users/{id}/avatar      avatar (PNG)
 * POST   /api/users/{id}/avatar      upload avatar if none exists (PNG body)
 * PUT    /api/users/{id}/avatar      overwrite existing avatar (PNG body)
 * DELETE /api/users/{id}/avatar      delete avatar
 * </pre>
 *
 * Servlet mappings do not support path parameters, so everything after {@code /api/users} arrives as the path info and
 * is matched against the patterns below.
 */
@WebServlet(urlPatterns = UserServlet.PATH + "/*")
public class UserServlet extends HttpServlet {

    static final String PATH = "/api/users";

    private static final String UUID_REGEX = "[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}";

    private static final Pattern USERS = Pattern.compile("/?");

    private static final Pattern USER = Pattern.compile("/(%s)".formatted(UUID_REGEX));

    private static final Pattern AVATAR = Pattern.compile("/(%s)/avatar".formatted(UUID_REGEX));

    private static final String APPLICATION_JSON = "application/json";

    private static final String IMAGE_PNG = "image/png";

    private UserService userService;

    private AvatarService avatarService;

    /**
     * Thread-safe and expensive to create, so one instance is shared by all requests to this servlet.
     */
    private Jsonb jsonb;

    @Override
    public void init() {
        userService = (UserService) getServletContext().getAttribute(UserService.class.getName());
        avatarService = (AvatarService) getServletContext().getAttribute(AvatarService.class.getName());
        jsonb = JsonbBuilder.create();
    }

    @Override
    public void destroy() {
        try {
            jsonb.close();
        } catch (Exception ex) {
            log("Cannot close JSON-B", ex);
        }
    }

    /**
     * Translates business exceptions thrown by any {@code doXxx} method into HTTP status codes.
     */
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            super.service(request, response);
        } catch (NotFoundException ex) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, ex.getMessage());
        } catch (AlreadyExistsException ex) {
            response.sendError(HttpServletResponse.SC_CONFLICT, ex.getMessage());
        } catch (InvalidDataException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, ex.getMessage());
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String path = pathInfo(request);
        Matcher matcher;
        if (USERS.matcher(path).matches()) {
            writeJson(response, GetUsersResponse.from(userService.findAll()));
        } else if ((matcher = USER.matcher(path)).matches()) {
            UUID id = UUID.fromString(matcher.group(1));
            GetUserResponse user = userService.find(id)
                    .map(GetUserResponse::from)
                    .orElseThrow(() -> new NotFoundException("User %s does not exist".formatted(id)));
            writeJson(response, user);
        } else if ((matcher = AVATAR.matcher(path)).matches()) {
            byte[] avatar = avatarService.find(UUID.fromString(matcher.group(1)));
            response.setContentType(IMAGE_PNG);
            response.setContentLength(avatar.length);
            response.getOutputStream().write(avatar);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Matcher matcher = AVATAR.matcher(pathInfo(request));
        if (!matcher.matches()) {
            rejectMethod(request, response);
            return;
        }
        if (!isPng(request)) {
            response.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE, "Expected " + IMAGE_PNG);
            return;
        }
        avatarService.create(UUID.fromString(matcher.group(1)), request.getInputStream().readAllBytes());
        response.setStatus(HttpServletResponse.SC_CREATED);
        response.setHeader("Location", request.getRequestURL().toString());
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Matcher matcher = AVATAR.matcher(pathInfo(request));
        if (!matcher.matches()) {
            rejectMethod(request, response);
            return;
        }
        if (!isPng(request)) {
            response.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE, "Expected " + IMAGE_PNG);
            return;
        }
        avatarService.update(UUID.fromString(matcher.group(1)), request.getInputStream().readAllBytes());
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Matcher matcher = AVATAR.matcher(pathInfo(request));
        if (!matcher.matches()) {
            rejectMethod(request, response);
            return;
        }
        avatarService.delete(UUID.fromString(matcher.group(1)));
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }

    /**
     * {@code /api/users} has no path info (null), {@code /api/users/} has {@code "/"}; both mean the collection.
     */
    private static String pathInfo(HttpServletRequest request) {
        String path = request.getPathInfo();
        return path == null ? "" : path;
    }

    private static boolean isPng(HttpServletRequest request) {
        String contentType = request.getContentType();
        // Content-Type may carry parameters, e.g. "image/png; charset=...".
        return contentType != null && contentType.split(";")[0].trim().equalsIgnoreCase(IMAGE_PNG);
    }

    /**
     * Known URL with an unsupported method gives 405 with an {@code Allow} header; an unknown URL gives 404.
     */
    private static void rejectMethod(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String path = pathInfo(request);
        if (USERS.matcher(path).matches() || USER.matcher(path).matches()) {
            response.setHeader("Allow", "GET, HEAD, OPTIONS");
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void writeJson(HttpServletResponse response, Object body) throws IOException {
        response.setContentType(APPLICATION_JSON);
        response.setCharacterEncoding("UTF-8");
        jsonb.toJson(body, response.getWriter());
    }

}
