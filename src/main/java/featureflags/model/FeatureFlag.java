package featureflags.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Item: belongs to one project and is owned by one user.
 */
@Getter
@Setter
@Builder
public class FeatureFlag {

    private UUID id;
    private String key;
    private String description;
    private boolean enabled;
    private FlagPurpose purpose;
    private LocalDate reviewOn;
    private Project project;
    private User owner;

}
