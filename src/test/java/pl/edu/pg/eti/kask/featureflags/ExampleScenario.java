package pl.edu.pg.eti.kask.featureflags;

import pl.edu.pg.eti.kask.featureflags.flag.entity.FeatureFlag;
import pl.edu.pg.eti.kask.featureflags.flag.entity.FlagPurpose;
import pl.edu.pg.eti.kask.featureflags.project.entity.Project;
import pl.edu.pg.eti.kask.featureflags.user.entity.User;
import pl.edu.pg.eti.kask.featureflags.user.entity.UserRole;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Reproducible test data for the example scenario described in THEME.md.
 */
final class ExampleScenario {

    final User admin = user("c4f8a7e2-1b3d-4e5f-8a9b-0c1d2e3f4a5b", "admin", "Administrator", UserRole.ADMIN,
            LocalDate.of(2026, 10, 1));

    final User alice = user("81e1c2d3-4f5a-4b6c-9d7e-8f9a0b1c2d3e", "alice", "Alice", UserRole.USER,
            LocalDate.of(2026, 10, 2));

    final User bob = user("9a2b3c4d-5e6f-4a7b-8c9d-0e1f2a3b4c5d", "bob", "Bob", UserRole.USER,
            LocalDate.of(2026, 10, 2));

    final User carol = user("ab3c4d5e-6f7a-4b8c-9d0e-1f2a3b4c5d6e", "carol", "Carol", UserRole.USER,
            LocalDate.of(2026, 10, 3));

    final Project onlineStore = project("5d1e2f3a-4b5c-4d6e-8f7a-9b0c1d2e3f4a", "Online store",
            "Public web shop", LocalDate.of(2026, 10, 1));

    final Project customerPortal = project("6e2f3a4b-5c6d-4e7f-9a8b-0c1d2e3f4a5b", "Customer portal",
            "Self-service area for customers", LocalDate.of(2026, 10, 1));

    final FeatureFlag newCheckout = flag("1a2b3c4d-0001-4000-8000-000000000001", "new-checkout",
            "New checkout flow", true, FlagPurpose.RELEASE, LocalDate.of(2026, 12, 1), onlineStore, alice);

    final FeatureFlag productSearch = flag("1a2b3c4d-0002-4000-8000-000000000002", "product-search",
            "Product search service", true, FlagPurpose.OPERATIONAL, null, onlineStore, bob);

    final FeatureFlag newProfile = flag("1a2b3c4d-0003-4000-8000-000000000003", "new-profile",
            "Redesigned profile page", false, FlagPurpose.RELEASE, LocalDate.of(2027, 1, 15), customerPortal, alice);

    final FeatureFlag newDashboard = flag("1a2b3c4d-0004-4000-8000-000000000004", "new-dashboard",
            "New account dashboard", false, FlagPurpose.RELEASE, null, customerPortal, carol);

    List<User> users() {
        return List.of(admin, alice, bob, carol);
    }

    List<Project> projects() {
        return List.of(onlineStore, customerPortal);
    }

    List<FeatureFlag> flags() {
        return List.of(newCheckout, productSearch, newProfile, newDashboard);
    }

    private static User user(String id, String login, String displayName, UserRole role, LocalDate registeredOn) {
        return User.builder()
                .id(UUID.fromString(id))
                .login(login)
                .displayName(displayName)
                .registeredOn(registeredOn)
                .role(role)
                .build();
    }

    private static Project project(String id, String name, String description, LocalDate createdOn) {
        return Project.builder()
                .id(UUID.fromString(id))
                .name(name)
                .description(description)
                .createdOn(createdOn)
                .archived(false)
                .build();
    }

    private static FeatureFlag flag(String id, String key, String description, boolean enabled, FlagPurpose purpose,
                                    LocalDate reviewOn, Project project, User owner) {
        FeatureFlag flag = FeatureFlag.builder()
                .id(UUID.fromString(id))
                .key(key)
                .description(description)
                .enabled(enabled)
                .purpose(purpose)
                .reviewOn(reviewOn)
                .project(project)
                .owner(owner)
                .build();
        project.getFlags().add(flag);
        owner.getFlags().add(flag);
        return flag;
    }

}
