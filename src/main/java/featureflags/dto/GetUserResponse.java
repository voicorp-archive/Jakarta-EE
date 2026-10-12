package featureflags.dto;

import featureflags.model.User;
import featureflags.model.UserRole;

import java.time.LocalDate;
import java.util.UUID;

/**
 * JSON representation of a user, without the model's relationships.
 */
public record GetUserResponse(UUID id, String login, String displayName, LocalDate registeredOn, UserRole role) {

    public static GetUserResponse from(User user) {
        return new GetUserResponse(user.getId(), user.getLogin(), user.getDisplayName(), user.getRegisteredOn(),
                user.getRole());
    }

}
