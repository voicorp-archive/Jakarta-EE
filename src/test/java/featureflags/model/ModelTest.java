package featureflags.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class ModelTest {

    @Test
    void flagBelongsToProjectAndOwner() {
        Project store = Project.builder()
                .id(UUID.randomUUID())
                .name("Online store")
                .description("Public web shop")
                .createdOn(LocalDate.of(2026, 10, 1))
                .build();
        User alice = User.builder()
                .id(UUID.randomUUID())
                .login("alice")
                .displayName("Alice")
                .registeredOn(LocalDate.of(2026, 10, 2))
                .role(UserRole.USER)
                .build();
        FeatureFlag checkout = FeatureFlag.builder()
                .id(UUID.randomUUID())
                .key("new-checkout")
                .description("New checkout flow")
                .enabled(true)
                .purpose(FlagPurpose.RELEASE)
                .reviewOn(LocalDate.of(2026, 12, 1))
                .project(store)
                .owner(alice)
                .build();
        store.getFlags().add(checkout);
        alice.getFlags().add(checkout);

        assertSame(store, checkout.getProject());
        assertSame(alice, checkout.getOwner());
        assertEquals(List.of(checkout), store.getFlags());
        assertEquals(List.of(checkout), alice.getFlags());
    }

}
