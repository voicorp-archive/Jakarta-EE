package featureflags.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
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

    private Project project;

    private User owner;

}
