package pl.edu.pg.eti.kask.featureflags;

import org.junit.jupiter.api.Test;
import pl.edu.pg.eti.kask.featureflags.flag.entity.FeatureFlag;
import pl.edu.pg.eti.kask.featureflags.project.entity.Project;
import pl.edu.pg.eti.kask.featureflags.user.entity.User;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DomainModelTest {

    private final ExampleScenario scenario = new ExampleScenario();

    @Test
    void projectContainsFlagsOfDifferentOwners() {
        assertEquals(
                List.of(scenario.newCheckout, scenario.productSearch),
                scenario.onlineStore.getFlags());
        assertSame(scenario.alice, scenario.newCheckout.getOwner());
        assertSame(scenario.bob, scenario.productSearch.getOwner());
    }

    @Test
    void ownerHasFlagsInDifferentProjects() {
        assertEquals(
                List.of(scenario.newCheckout, scenario.newProfile),
                scenario.alice.getFlags());
        assertSame(scenario.onlineStore, scenario.newCheckout.getProject());
        assertSame(scenario.customerPortal, scenario.newProfile.getProject());
    }

    @Test
    void everyFlagIsListedByItsProjectAndOwner() {
        for (FeatureFlag flag : scenario.flags()) {
            assertAll(flag.getKey(),
                    () -> assertTrue(flag.getProject().getFlags().contains(flag)),
                    () -> assertTrue(flag.getOwner().getFlags().contains(flag)));
        }
    }

    @Test
    void toStringSkipsBidirectionalRelationships() {
        assertAll(scenario.flags().stream().map(flag -> () -> assertDoesNotThrow(flag::toString)));
        assertAll(scenario.projects().stream().map(project -> () -> assertDoesNotThrow(project::toString)));
        assertAll(scenario.users().stream().map(user -> () -> assertDoesNotThrow(user::toString)));
    }

    @Test
    void equalityIsBasedOnIdentifier() {
        UUID id = scenario.alice.getId();
        User sameIdentity = User.builder().id(id).login("renamed").build();

        assertEquals(scenario.alice, sameIdentity);
        assertEquals(scenario.alice.hashCode(), sameIdentity.hashCode());
        assertNotEquals(scenario.alice, scenario.bob);
    }

    @Test
    void instancesWithoutIdentifierAreEqualOnlyToThemselves() {
        assertDistinctWithoutIdentifier(new Project(), new Project());
        assertDistinctWithoutIdentifier(new FeatureFlag(), new FeatureFlag());
        assertDistinctWithoutIdentifier(new User(), new User());
    }

    @Test
    void hashCodeStaysStableWhenIdentifierIsAssigned() {
        User user = new User();
        Set<User> users = new HashSet<>(Set.of(user));

        user.setId(UUID.randomUUID());

        assertTrue(users.contains(user));
    }

    @Test
    void newInstancesStartWithEmptyMutableFlagLists() {
        Project project = new Project();
        User user = new User();
        FeatureFlag flag = new FeatureFlag();

        project.getFlags().add(flag);
        user.getFlags().add(flag);

        assertEquals(1, project.getFlags().size());
        assertEquals(1, user.getFlags().size());
        assertTrue(Project.builder().build().getFlags().isEmpty());
    }

    private static void assertDistinctWithoutIdentifier(Object first, Object second) {
        assertEquals(first, first);
        assertNotEquals(first, second);
        assertEquals(2, new HashSet<>(List.of(first, second)).size());
    }

}
