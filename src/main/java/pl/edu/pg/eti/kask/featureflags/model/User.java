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
 * A person using the flag management panel.
 */
@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "flags")
public class User {

    private UUID id;

    private String login;

    private String displayName;

    private LocalDate registeredOn;

    private UserRole role;

    /**
     * One user owns many flags (1:N).
     */
    @Builder.Default
    private List<FeatureFlag> flags = new ArrayList<>();

}
