package featureflags.controller;

import featureflags.service.AvatarService;
import featureflags.service.UserService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

@WebServlet("/api/avatars/*")
public class AvatarServlet extends HttpServlet {

    private UserService userService;

    private AvatarService avatarService;

    @Override
    public void init() {
        userService = (UserService) getServletContext().getAttribute(UserService.class.getName());
        avatarService = (AvatarService) getServletContext().getAttribute(AvatarService.class.getName());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Optional<UUID> id = id(request);
        Optional<byte[]> avatar = id.isPresent() ? avatarService.find(id.get()) : Optional.empty();
        if (avatar.isPresent()) {
            response.setContentType("image/png");
            response.getOutputStream().write(avatar.get());
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Optional<UUID> id = id(request);
        if (id.isEmpty() || userService.find(id.get()).isEmpty()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        } else if (!isPng(request)) {
            response.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
        } else if (!avatarService.create(id.get(), request.getInputStream().readAllBytes())) {
            response.sendError(HttpServletResponse.SC_CONFLICT);
        } else {
            response.setStatus(HttpServletResponse.SC_CREATED);
            response.setHeader("Location", request.getRequestURL().toString());
        }
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Optional<UUID> id = id(request);
        if (id.isEmpty()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        } else if (!isPng(request)) {
            response.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
        } else if (!avatarService.update(id.get(), request.getInputStream().readAllBytes())) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        } else {
            response.setStatus(HttpServletResponse.SC_NO_CONTENT);
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Optional<UUID> id = id(request);
        if (id.isEmpty() || !avatarService.delete(id.get())) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        } else {
            response.setStatus(HttpServletResponse.SC_NO_CONTENT);
        }
    }

    private static Optional<UUID> id(HttpServletRequest request) {
        String path = request.getPathInfo();
        if (path == null) {
            return Optional.empty();
        }
        try {
            return Optional.of(UUID.fromString(path.substring(1)));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    private static boolean isPng(HttpServletRequest request) {
        return "image/png".equals(request.getContentType());
    }

}
