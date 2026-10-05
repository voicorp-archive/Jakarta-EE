package pl.edu.pg.eti.kask.featureflags.flag.entity;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import pl.edu.pg.eti.kask.featureflags.project.entity.Project;
import pl.edu.pg.eti.kask.featureflags.user.entity.User;

import java.time.LocalDate;
import java.util.UUID;

/**
 * A named switch representing whether a feature in a project is enabled. The key is unique within its project.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@ToString
public class FeatureFlag {

    private UUID id;

    private String key;

    private String description;

    private boolean enabled;

    private FlagPurpose purpose;

    /**
     * Optional date for checking whether the flag is still needed. Reaching it does not change the flag's state.
     */
    private LocalDate reviewOn;

    @ToString.Exclude
    private Project project;

    @ToString.Exclude
    private User owner;

    /**
     * Instances are equal when they share an assigned identifier. Instances without one are equal only to themselves.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof FeatureFlag other && id != null && id.equals(other.getId());
    }

    /**
     * Constant for the class, so the hash stays stable when the identifier is assigned after insertion into a
     * hash-based collection.
     */
    @Override
    public int hashCode() {
        return FeatureFlag.class.hashCode();
    }

}
