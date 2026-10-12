package featureflags.controller;

import featureflags.dto.GetUserResponse;
import featureflags.service.AvatarService;
import featureflags.service.UserService;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.SneakyThrows;

import java.io.IOException;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <pre>
 * GET    /api/users               list users (JSON)
 * GET    /api/users/{id}          one user (JSON)
 * GET    /api/users/{id}/avatar   avatar (PNG)
 * POST   /api/users/{id}/avatar   upload avatar if none exists
 * PUT    /api/users/{id}/avatar   overwrite existing avatar
 * DELETE /api/users/{id}/avatar   delete avatar
 * </pre>
 * Servlet mappings have no path parameters, so the part after {@code /api/users} (path info) is matched by hand.
 */
@WebServlet("/api/users/*")
public class UserServlet extends HttpServlet {

    private static final String UUID_REGEX = "([0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12})";

    private static final Pattern USER = Pattern.compile("/" + UUID_REGEX);

    private static final Pattern AVATAR = Pattern.compile("/" + UUID_REGEX + "/avatar");

    private UserService userService;

    private AvatarService avatarService;

    private Jsonb jsonb;

    @Override
    public void init() {
        userService = (UserService) getServletContext().getAttribute(UserService.class.getName());
        avatarService = (AvatarService) getServletContext().getAttribute(AvatarService.class.getName());
        jsonb = JsonbBuilder.create();
    }

    @SneakyThrows
    @Override
    public void destroy() {
        jsonb.close();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String path = Objects.requireNonNullElse(request.getPathInfo(), "/");
        Matcher user = USER.matcher(path);
        Matcher avatar = AVATAR.matcher(path);

        if (path.equals("/")) {
            writeJson(response, userService.findAll().stream().map(GetUserResponse::from).toList());
        } else if (user.matches()) {
            Optional<GetUserResponse> found = userService.find(id(user)).map(GetUserResponse::from);
            if (found.isPresent()) {
                writeJson(response, found.get());
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } else if (avatar.matches()) {
            // A user that does not exist has no avatar file, so this also covers unknown users.
            Optional<byte[]> found = avatarService.find(id(avatar));
            if (found.isPresent()) {
                response.setContentType("image/png");
                response.getOutputStream().write(found.get());
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        Matcher avatar = AVATAR.matcher(Objects.requireNonNullElse(request.getPathInfo(), "/"));
        if (!avatar.matches()) {
            super.doPost(request, response); // 405 Method Not Allowed
        } else if (userService.find(id(avatar)).isEmpty()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        } else if (!"image/png".equals(request.getContentType())) {
            response.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
        } else if (!avatarService.create(id(avatar), request.getInputStream().readAllBytes())) {
            response.sendError(HttpServletResponse.SC_CONFLICT);
        } else {
            response.setStatus(HttpServletResponse.SC_CREATED);
            response.setHeader("Location", request.getRequestURL().toString());
        }
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        Matcher avatar = AVATAR.matcher(Objects.requireNonNullElse(request.getPathInfo(), "/"));
        if (!avatar.matches()) {
            super.doPut(request, response); // 405 Method Not Allowed
        } else if (!"image/png".equals(request.getContentType())) {
            response.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
        } else if (!avatarService.update(id(avatar), request.getInputStream().readAllBytes())) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        } else {
            response.setStatus(HttpServletResponse.SC_NO_CONTENT);
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        Matcher avatar = AVATAR.matcher(Objects.requireNonNullElse(request.getPathInfo(), "/"));
        if (!avatar.matches()) {
            super.doDelete(request, response); // 405 Method Not Allowed
        } else if (!avatarService.delete(id(avatar))) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        } else {
            response.setStatus(HttpServletResponse.SC_NO_CONTENT);
        }
    }

    private static UUID id(Matcher matcher) {
        return UUID.fromString(matcher.group(1));
    }

    private void writeJson(HttpServletResponse response, Object body) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        jsonb.toJson(body, response.getWriter());
    }

}
