package featureflags.model;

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

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "flags")
public class User {

    private UUID id;

    private String login;

    private String displayName;

    private LocalDate registeredOn;

    private UserRole role;

    @Builder.Default
    private List<FeatureFlag> flags = new ArrayList<>();

}
