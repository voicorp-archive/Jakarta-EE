package pl.edu.pg.eti.kask.featureflags.configuration;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import pl.edu.pg.eti.kask.featureflags.repository.AvatarRepository;
import pl.edu.pg.eti.kask.featureflags.repository.UserRepository;
import pl.edu.pg.eti.kask.featureflags.service.AvatarService;
import pl.edu.pg.eti.kask.featureflags.service.UserService;

import java.nio.file.Path;

/**
 * Runs once when the application starts. Creates repositories and services, wires them together by hand, and stores
 * the services as servlet context (application scope) attributes, keyed by class name, for servlets to look up.
 * Registered in {@code web.xml} so it runs before {@link InitializeData}.
 */
public class CreateServices implements ServletContextListener {

    static final String AVATAR_DIRECTORY_PARAM = "avatarDirectory";

    @Override
    public void contextInitialized(ServletContextEvent event) {
        ServletContext context = event.getServletContext();

        String avatarDirectory = context.getInitParameter(AVATAR_DIRECTORY_PARAM);
        if (avatarDirectory == null || avatarDirectory.isBlank()) {
            throw new IllegalStateException("Missing context parameter " + AVATAR_DIRECTORY_PARAM + " in web.xml");
        }

        UserRepository userRepository = new UserRepository();
        AvatarRepository avatarRepository = new AvatarRepository(Path.of(avatarDirectory));

        context.setAttribute(UserService.class.getName(), new UserService(userRepository));
        context.setAttribute(AvatarService.class.getName(), new AvatarService(userRepository, avatarRepository));
        context.log("Avatars are stored in " + Path.of(avatarDirectory).toAbsolutePath());
    }

}
