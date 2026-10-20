package featureflags.controller;

import featureflags.dto.GetUserResponse;
import featureflags.dto.PostUserRequest;
import featureflags.service.UserService;
import jakarta.inject.Inject;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.util.UUID;

@WebServlet("/api/users/*")
public class UserServlet extends AbstractResourceServlet {

    @Inject
    private UserService userService;

    private Jsonb jsonb;

    @Override
    public void init() {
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
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        if (!isCollection(request)) {
            super.doPost(request, response);
            return;
        }
        PostUserRequest body = jsonb.fromJson(request.getReader(), PostUserRequest.class);
        UUID id = UUID.randomUUID();
        userService.create(body.toUser(id, LocalDate.now()));
        response.setStatus(HttpServletResponse.SC_CREATED);
        response.setHeader("Location", request.getRequestURL() + "/" + id);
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

    private void writeJson(HttpServletResponse response, Object body) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        jsonb.toJson(body, response.getWriter());
    }

}
