package featureflags.dto;

import featureflags.model.FeatureFlag;
import featureflags.model.FlagPurpose;
import featureflags.model.Project;

import java.time.LocalDate;
import java.util.UUID;

public record PutFlagRequest(String key, String description, boolean enabled, FlagPurpose purpose,
                             LocalDate reviewOn) {

    public FeatureFlag toFlag(UUID id, Project project) {
        return FeatureFlag.builder()
                .id(id)
                .key(key)
                .description(description)
                .enabled(enabled)
                .purpose(purpose)
                .reviewOn(reviewOn)
                .project(project)
                .build();
    }

}
