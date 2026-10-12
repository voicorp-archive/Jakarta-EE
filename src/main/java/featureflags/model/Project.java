package featureflags.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Category: groups flags of one application.
 */
@Getter
@Setter
@Builder
public class Project {

    private UUID id;
    private String name;
    private String description;
    private LocalDate createdOn;
    private boolean archived;
    private List<FeatureFlag> flags;

}
