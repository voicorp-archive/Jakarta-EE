package featureflags.dto;

import featureflags.model.FeatureFlag;
import featureflags.model.FlagPurpose;

import java.time.LocalDate;
import java.util.UUID;

public record GetFlagResponse(UUID id, String key, String description, boolean enabled, FlagPurpose purpose,
                              LocalDate reviewOn, String owner) {

    public static GetFlagResponse from(FeatureFlag flag) {
        return new GetFlagResponse(flag.getId(), flag.getKey(), flag.getDescription(), flag.isEnabled(),
                flag.getPurpose(), flag.getReviewOn(),
                flag.getOwner() == null ? null : flag.getOwner().getLogin());
    }

}
