package featureflags.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
public class User {

    private UUID id;
    private String login;
    private String displayName;
    private LocalDate registeredOn;
    private UserRole role;
    private List<FeatureFlag> flags;

}
