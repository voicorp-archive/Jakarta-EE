package featureflags.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;

import java.io.IOException;
import java.util.UUID;

public abstract class AbstractResourceServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            super.service(request, response);
        } catch (WebApplicationException e) {
            response.sendError(e.getResponse().getStatus());
        }
    }

    protected static UUID id(HttpServletRequest request) {
        String path = request.getPathInfo();
        if (path == null) {
            throw new NotFoundException();
        }
        try {
            return UUID.fromString(path.substring(1));
        } catch (IllegalArgumentException e) {
            throw new NotFoundException();
        }
    }

}
