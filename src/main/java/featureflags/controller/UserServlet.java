package featureflags.controller;

import featureflags.dto.GetUserResponse;
import featureflags.exception.NotFoundException;
import featureflags.service.UserService;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.UUID;

@WebServlet("/api/users/*")
public class UserServlet extends HttpServlet {

    private UserService userService;

    private Jsonb jsonb;

    @Override
    public void init() {
        userService = (UserService) getServletContext().getAttribute(UserService.class.getName());
        jsonb = JsonbBuilder.create();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (isCollection(request)) {
            writeJson(response, userService.findAll().stream().map(GetUserResponse::from).toList());
        } else {
            writeJson(response, GetUserResponse.from(userService.find(id(request))));
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        if (isCollection(request)) {
            super.doDelete(request, response);
        } else {
            userService.delete(id(request));
            response.setStatus(HttpServletResponse.SC_NO_CONTENT);
        }
    }

    private static boolean isCollection(HttpServletRequest request) {
        String path = request.getPathInfo();
        return path == null || path.equals("/");
    }

    private static UUID id(HttpServletRequest request) {
        try {
            return UUID.fromString(request.getPathInfo().substring(1));
        } catch (IllegalArgumentException e) {
            throw new NotFoundException();
        }
    }

    private void writeJson(HttpServletResponse response, Object body) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        jsonb.toJson(body, response.getWriter());
    }

}
