package pl.edu.pg.eti.kask.featureflags.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Item: a named switch belonging to one project and owned by one user.
 */
@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"project", "owner"})
public class FeatureFlag {

    private UUID id;

    private String key;

    private String description;

    private boolean enabled;

    private FlagPurpose purpose;

    private LocalDate reviewOn;

    /**
     * Many flags belong to one project (N:1).
     */
    private Project project;

    /**
     * Many flags are owned by one user (N:1).
     */
    private User owner;

}
