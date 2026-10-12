package featureflags;

import featureflags.model.User;
import featureflags.model.UserRole;
import featureflags.repository.AvatarRepository;
import featureflags.repository.UserRepository;
import featureflags.service.AvatarService;
import featureflags.service.UserService;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.UUID;

/**
 * On startup: creates the services, stores them in the servlet context (application scope), and loads test users.
 */
@WebListener
public class ApplicationInitializer implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        ServletContext context = event.getServletContext();
        Path avatarDirectory = Path.of(context.getInitParameter("avatarDirectory")); // from web.xml

        UserService userService = new UserService(new UserRepository());
        context.setAttribute(UserService.class.getName(), userService);
        context.setAttribute(AvatarService.class.getName(), new AvatarService(new AvatarRepository(avatarDirectory)));

        // Fixed ids, so request.http works after every restart.
        userService.create(user("c4804e0f-769e-4ab9-9ebe-0578fb4f00a6", "mayor", "Mayor of Machinarium", UserRole.ADMIN));
        userService.create(user("81e1c2a9-7f57-439b-b53d-6db88b071e4e", "josef", "Josef", UserRole.USER));
        userService.create(user("ed6cfb2a-cad7-47dd-9b56-9d1e3c7a4197", "berta", "Berta", UserRole.USER));
        userService.create(user("f08ef7e3-7f2a-4378-b1fb-2922d730c70d", "blackcap", "Black Cap Leader", UserRole.USER));
    }

    private static User user(String id, String login, String displayName, UserRole role) {
        return User.builder()
                .id(UUID.fromString(id))
                .login(login)
                .displayName(displayName)
                .registeredOn(LocalDate.of(2026, 10, 1))
                .role(role)
                .build();
    }

}
