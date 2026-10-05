package pl.edu.pg.eti.kask.featureflags.project.entity;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import pl.edu.pg.eti.kask.featureflags.flag.entity.FeatureFlag;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * An application or product whose feature flags are grouped together.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@ToString
public class Project {

    private UUID id;

    private String name;

    private String description;

    private LocalDate createdOn;

    private boolean archived;

    @ToString.Exclude
    @Builder.Default
    private List<FeatureFlag> flags = new ArrayList<>();

    /**
     * Instances are equal when they share an assigned identifier. Instances without one are equal only to themselves.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof Project other && id != null && id.equals(other.getId());
    }

    /**
     * Constant for the class, so the hash stays stable when the identifier is assigned after insertion into a
     * hash-based collection.
     */
    @Override
    public int hashCode() {
        return Project.class.hashCode();
    }

}
