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

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.UUID;

@WebListener
public class ApplicationInitializer implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        ServletContext context = event.getServletContext();
        Path avatarDirectory = Path.of(context.getInitParameter("avatarDirectory"));

        UserRepository userRepository = new UserRepository();
        AvatarRepository avatarRepository = new AvatarRepository(avatarDirectory);
        UserService userService = new UserService(userRepository, avatarRepository);
        context.setAttribute(UserService.class.getName(), userService);
        context.setAttribute(AvatarService.class.getName(), new AvatarService(userRepository, avatarRepository));

        userService.create(user("mayor", "Mayor of Machinarium", UserRole.ADMIN));
        userService.create(user("josef", "Josef", UserRole.USER));
        userService.create(user("berta", "Berta", UserRole.USER));
        userService.create(user("blackcap", "Black Cap Leader", UserRole.USER));
    }

    private static User user(String login, String displayName, UserRole role) {
        return User.builder()
                .id(UUID.nameUUIDFromBytes(login.getBytes(StandardCharsets.UTF_8)))
                .login(login)
                .displayName(displayName)
                .registeredOn(LocalDate.of(2026, 10, 1))
                .role(role)
                .build();
    }

}
