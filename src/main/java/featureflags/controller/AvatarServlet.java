package featureflags.controller;

import featureflags.service.AvatarService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.UUID;

@WebServlet("/api/avatars/*")
public class AvatarServlet extends AbstractResourceServlet {

    private AvatarService avatarService;

    @Override
    public void init() {
        avatarService = (AvatarService) getServletContext().getAttribute(AvatarService.class.getName());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        byte[] avatar = avatarService.find(id(request));
        response.setContentType("image/png");
        response.getOutputStream().write(avatar);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        UUID id = id(request);
        if (!isPng(request)) {
            response.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
            return;
        }
        avatarService.create(id, request.getInputStream().readAllBytes());
        response.setStatus(HttpServletResponse.SC_CREATED);
        response.setHeader("Location", request.getRequestURL().toString());
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        UUID id = id(request);
        if (!isPng(request)) {
            response.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
            return;
        }
        avatarService.update(id, request.getInputStream().readAllBytes());
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        avatarService.delete(id(request));
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }

    private static boolean isPng(HttpServletRequest request) {
        return "image/png".equals(request.getContentType());
    }

}
