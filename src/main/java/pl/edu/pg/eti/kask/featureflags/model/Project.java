package pl.edu.pg.eti.kask.featureflags.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Category: an application or product whose flags are grouped together.
 */
@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "flags")
public class Project {

    private UUID id;

    private String name;

    private String description;

    private LocalDate createdOn;

    private boolean archived;

    /**
     * One project has many flags (1:N).
     */
    @Builder.Default
    private List<FeatureFlag> flags = new ArrayList<>();

}
