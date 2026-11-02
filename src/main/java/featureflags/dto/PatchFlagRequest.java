package featureflags.dto;

import featureflags.model.FeatureFlag;
import featureflags.model.FlagPurpose;

import java.time.LocalDate;

public record PatchFlagRequest(String key, String description, Boolean enabled, FlagPurpose purpose,
                               LocalDate reviewOn) {

    public void applyTo(FeatureFlag flag) {
        if (key != null) {
            flag.setKey(key);
        }
        if (description != null) {
            flag.setDescription(description);
        }
        if (enabled != null) {
            flag.setEnabled(enabled);
        }
        if (purpose != null) {
            flag.setPurpose(purpose);
        }
        if (reviewOn != null) {
            flag.setReviewOn(reviewOn);
        }
    }

}
