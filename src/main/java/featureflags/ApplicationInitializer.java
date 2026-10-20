package featureflags;

import featureflags.model.FeatureFlag;
import featureflags.model.FlagPurpose;
import featureflags.model.Project;
import featureflags.model.User;
import featureflags.model.UserRole;
import featureflags.service.FeatureFlagService;
import featureflags.service.ProjectService;
import featureflags.service.UserService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

@ApplicationScoped
public class ApplicationInitializer {

    private static final Logger LOGGER = Logger.getLogger(ApplicationInitializer.class.getName());

    @Inject
    private UserService userService;

    @Inject
    private ProjectService projectService;

    @Inject
    private FeatureFlagService featureFlagService;

    public void contextInitialized(@Observes @Initialized(ApplicationScoped.class) Object init) {
        if (userService.findAll().isEmpty()) {
            LOGGER.info("Database is empty, creating test data");
            createTestData();
        } else {
            LOGGER.info("Database already has data, skipping test data");
        }
        logProjects();
    }

    private void createTestData() {
        for (User user : List.of(
                user("mayor", "Mayor of Machinarium", UserRole.ADMIN),
                user("josef", "Josef", UserRole.USER),
                user("berta", "Berta", UserRole.USER),
                user("blackcap", "Black Cap Leader", UserRole.USER))) {
            userService.create(user);
            LOGGER.info("Created user " + user.getLogin() + " role=" + user.getRole());
        }

        Project store = project("Online store", "Shop front and checkout");
        Project portal = project("Customer portal", "Self-service account pages");
        projectService.create(store);
        projectService.create(portal);

        featureFlagService.create(flag(store, "new-checkout", "Redesigned checkout flow", true, FlagPurpose.RELEASE,
                LocalDate.of(2026, 12, 1)));
        featureFlagService.create(flag(store, "product-search", "Search backed by the new index", false,
                FlagPurpose.OPERATIONAL, null));
        featureFlagService.create(flag(portal, "new-profile", "Redesigned profile page", false, FlagPurpose.RELEASE,
                LocalDate.of(2027, 1, 15)));
        featureFlagService.create(flag(portal, "new-dashboard", "Dashboard with usage charts", true,
                FlagPurpose.RELEASE, null));
    }

    private void logProjects() {
        for (Project project : projectService.findAll()) {
            LOGGER.info("Project " + project.getName() + ":");
            for (FeatureFlag flag : featureFlagService.findAllByProject(project.getId())) {
                LOGGER.info("  " + flag.getKey() + " enabled=" + flag.isEnabled() + " purpose=" + flag.getPurpose());
            }
        }
    }

    private static User user(String login, String displayName, UserRole role) {
        return User.builder()
                .id(uuid(login))
                .login(login)
                .displayName(displayName)
                .registeredOn(LocalDate.of(2026, 10, 1))
                .role(role)
                .build();
    }

    private static Project project(String name, String description) {
        return Project.builder()
                .id(uuid(name))
                .name(name)
                .description(description)
                .createdOn(LocalDate.of(2026, 10, 1))
                .archived(false)
                .build();
    }

    private static FeatureFlag flag(Project project, String key, String description, boolean enabled,
                                    FlagPurpose purpose, LocalDate reviewOn) {
        return FeatureFlag.builder()
                .id(uuid(project.getName() + "/" + key))
                .key(key)
                .description(description)
                .enabled(enabled)
                .purpose(purpose)
                .reviewOn(reviewOn)
                .project(project)
                .build();
    }

    private static UUID uuid(String name) {
        return UUID.nameUUIDFromBytes(name.getBytes(StandardCharsets.UTF_8));
    }

}
