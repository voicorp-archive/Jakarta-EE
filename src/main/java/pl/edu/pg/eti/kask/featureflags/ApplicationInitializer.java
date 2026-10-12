package pl.edu.pg.eti.kask.featureflags;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import pl.edu.pg.eti.kask.featureflags.model.User;
import pl.edu.pg.eti.kask.featureflags.model.UserRole;
import pl.edu.pg.eti.kask.featureflags.repository.AvatarRepository;
import pl.edu.pg.eti.kask.featureflags.repository.UserRepository;
import pl.edu.pg.eti.kask.featureflags.service.AvatarService;
import pl.edu.pg.eti.kask.featureflags.service.UserService;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Runs once when the application starts. Creates the repositories and services, stores the services in the servlet
 * context (application scope) for servlets to look up, and loads test users.
 */
@WebListener
public class ApplicationInitializer implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        ServletContext context = event.getServletContext();

        // Configured in web.xml, so it can change without touching the code.
        Path avatarDirectory = Path.of(context.getInitParameter("avatarDirectory"));

        UserRepository userRepository = new UserRepository();
        UserService userService = new UserService(userRepository);
        AvatarService avatarService = new AvatarService(new AvatarRepository(avatarDirectory));

        context.setAttribute(UserService.class.getName(), userService);
        context.setAttribute(AvatarService.class.getName(), avatarService);

        // Fixed ids so request.http can refer to the same users after every restart.
        userService.create(user("c4804e0f-769e-4ab9-9ebe-0578fb4f00a6", "admin", "Administrator",
                LocalDate.of(2026, 9, 1), UserRole.ADMIN));
        userService.create(user("81e1c2a9-7f57-439b-b53d-6db88b071e4e", "alice", "Alice Smith",
                LocalDate.of(2026, 9, 15), UserRole.USER));
        userService.create(user("ed6cfb2a-cad7-47dd-9b56-9d1e3c7a4197", "bob", "Bob Johnson",
                LocalDate.of(2026, 10, 1), UserRole.USER));
        userService.create(user("f08ef7e3-7f2a-4378-b1fb-2922d730c70d", "carol", "Carol Williams",
                LocalDate.of(2026, 10, 5), UserRole.USER));
    }

    private static User user(String id, String login, String displayName, LocalDate registeredOn, UserRole role) {
        return User.builder()
                .id(UUID.fromString(id))
                .login(login)
                .displayName(displayName)
                .registeredOn(registeredOn)
                .role(role)
                .build();
    }

}
