package featureflags;

import featureflags.model.FeatureFlag;
import featureflags.model.FlagPurpose;
import featureflags.model.Project;
import featureflags.model.User;
import featureflags.model.UserRole;
import featureflags.repository.FeatureFlagRepository;
import featureflags.repository.ProjectRepository;
import featureflags.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.security.enterprise.identitystore.Pbkdf2PasswordHash;
import jakarta.transaction.Transactional;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

@ApplicationScoped
public class ApplicationInitializer {

    private static final Logger LOGGER = Logger.getLogger(ApplicationInitializer.class.getName());

    @Inject
    private UserRepository userRepository;

    @Inject
    private ProjectRepository projectRepository;

    @Inject
    private FeatureFlagRepository featureFlagRepository;

    @Inject
    private Pbkdf2PasswordHash passwordHash;

    @Transactional
    public void contextInitialized(@Observes @Initialized(ApplicationScoped.class) Object init) {
        if (userRepository.findAll().isEmpty()) {
            LOGGER.info("Database is empty, creating test data");
            createTestData();
        } else {
            LOGGER.info("Database already has data, skipping test data");
        }
        logProjects();
    }

    private void createTestData() {
        User mayor = user("mayor", "Mayor of Machinarium", UserRole.ADMIN, "adminadmin");
        User josef = user("josef", "Josef", UserRole.USER, "useruser");
        User berta = user("berta", "Berta", UserRole.USER, "useruser");
        User blackcap = user("blackcap", "Black Cap Leader", UserRole.USER, "useruser");
        for (User user : List.of(mayor, josef, berta, blackcap)) {
            userRepository.create(user);
            LOGGER.info("Created user " + user.getLogin() + " role=" + user.getRole());
        }

        Project store = project("Online store", "Shop front and checkout");
        Project portal = project("Customer portal", "Self-service account pages");
        projectRepository.create(store);
        projectRepository.create(portal);

        create(flag(store, josef, "new-checkout", "Redesigned checkout flow", true, FlagPurpose.RELEASE,
                LocalDate.of(2026, 12, 1)));
        create(flag(store, berta, "product-search", "Search backed by the new index", false,
                FlagPurpose.OPERATIONAL, null));
        create(flag(portal, josef, "new-profile", "Redesigned profile page", false, FlagPurpose.RELEASE,
                LocalDate.of(2027, 1, 15)));
        create(flag(portal, blackcap, "new-dashboard", "Dashboard with usage charts", true,
                FlagPurpose.RELEASE, null));
    }

    private void create(FeatureFlag flag) {
        flag.getProject().getFlags().add(flag);
        flag.getOwner().getFlags().add(flag);
        featureFlagRepository.create(flag);
    }

    private void logProjects() {
        for (Project project : projectRepository.findAll()) {
            LOGGER.info("Project " + project.getName() + ":");
            for (FeatureFlag flag : project.getFlags()) {
                LOGGER.info("  " + flag.getKey() + " enabled=" + flag.isEnabled() + " purpose=" + flag.getPurpose()
                        + " owner=" + (flag.getOwner() == null ? "none" : flag.getOwner().getLogin()));
            }
        }
    }

    private User user(String login, String displayName, UserRole role, String password) {
        return User.builder()
                .id(uuid(login))
                .login(login)
                .displayName(displayName)
                .registeredOn(LocalDate.of(2026, 10, 1))
                .role(role)
                .password(passwordHash.generate(password.toCharArray()))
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

    private static FeatureFlag flag(Project project, User owner, String key, String description, boolean enabled,
                                    FlagPurpose purpose, LocalDate reviewOn) {
        return FeatureFlag.builder()
                .id(uuid(project.getName() + "/" + key))
                .key(key)
                .description(description)
                .enabled(enabled)
                .purpose(purpose)
                .reviewOn(reviewOn)
                .project(project)
                .owner(owner)
                .build();
    }

    private static UUID uuid(String name) {
        return UUID.nameUUIDFromBytes(name.getBytes(StandardCharsets.UTF_8));
    }

}
