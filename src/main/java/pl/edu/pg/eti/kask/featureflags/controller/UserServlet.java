package pl.edu.pg.eti.kask.featureflags.controller;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pl.edu.pg.eti.kask.featureflags.dto.GetUserResponse;
import pl.edu.pg.eti.kask.featureflags.dto.GetUsersResponse;
import pl.edu.pg.eti.kask.featureflags.model.User;
import pl.edu.pg.eti.kask.featureflags.service.AvatarService;
import pl.edu.pg.eti.kask.featureflags.service.UserService;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * HTTP controller for users and their avatars. Parses the URL, checks headers, calls the services, and picks status
 * codes.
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
@WebServlet("/api/users/*")
public class UserServlet extends HttpServlet {

    private static final String UUID_REGEX = "[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}";

    private static final Pattern USERS = Pattern.compile("/?");

    private static final Pattern USER = Pattern.compile("/(" + UUID_REGEX + ")");

    private static final Pattern AVATAR = Pattern.compile("/(" + UUID_REGEX + ")/avatar");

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

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String path = pathInfo(request);
        Matcher user = USER.matcher(path);
        Matcher avatar = AVATAR.matcher(path);

        if (USERS.matcher(path).matches()) {
            writeJson(response, GetUsersResponse.from(userService.findAll()));
        } else if (user.matches()) {
            Optional<User> found = userService.find(UUID.fromString(user.group(1)));
            if (found.isEmpty()) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            writeJson(response, GetUserResponse.from(found.get()));
        } else if (avatar.matches()) {
            UUID id = UUID.fromString(avatar.group(1));
            Optional<byte[]> found = userExists(id) ? avatarService.find(id) : Optional.empty();
            if (found.isEmpty()) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            response.setContentType("image/png");
            response.setContentLength(found.get().length);
            response.getOutputStream().write(found.get());
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Matcher avatar = AVATAR.matcher(pathInfo(request));
        if (!avatar.matches()) {
            rejectMethod(request, response);
            return;
        }
        UUID id = UUID.fromString(avatar.group(1));
        if (!userExists(id)) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        } else if (!isPng(request)) {
            response.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
        } else if (!avatarService.create(id, request.getInputStream().readAllBytes())) {
            response.sendError(HttpServletResponse.SC_CONFLICT);
        } else {
            response.setStatus(HttpServletResponse.SC_CREATED);
            response.setHeader("Location", request.getRequestURL().toString());
        }
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Matcher avatar = AVATAR.matcher(pathInfo(request));
        if (!avatar.matches()) {
            rejectMethod(request, response);
            return;
        }
        UUID id = UUID.fromString(avatar.group(1));
        if (!userExists(id)) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        } else if (!isPng(request)) {
            response.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
        } else if (!avatarService.update(id, request.getInputStream().readAllBytes())) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        } else {
            response.setStatus(HttpServletResponse.SC_NO_CONTENT);
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Matcher avatar = AVATAR.matcher(pathInfo(request));
        if (!avatar.matches()) {
            rejectMethod(request, response);
            return;
        }
        UUID id = UUID.fromString(avatar.group(1));
        if (!userExists(id) || !avatarService.delete(id)) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        } else {
            response.setStatus(HttpServletResponse.SC_NO_CONTENT);
        }
    }

    private boolean userExists(UUID id) {
        return userService.find(id).isPresent();
    }

    /**
     * {@code /api/users} has no path info (null), {@code /api/users/} has {@code "/"}; both mean the collection.
     */
    private static String pathInfo(HttpServletRequest request) {
        String path = request.getPathInfo();
        return path == null ? "" : path;
    }

    private static boolean isPng(HttpServletRequest request) {
        return "image/png".equals(request.getContentType());
    }

    /**
     * A known URL with an unsupported method gives 405 with an {@code Allow} header; an unknown URL gives 404.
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
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        jsonb.toJson(body, response.getWriter());
    }

}
