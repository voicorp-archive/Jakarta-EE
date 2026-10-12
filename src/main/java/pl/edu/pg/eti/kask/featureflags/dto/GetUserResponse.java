package pl.edu.pg.eti.kask.featureflags.dto;

import pl.edu.pg.eti.kask.featureflags.model.User;
import pl.edu.pg.eti.kask.featureflags.model.UserRole;

import java.time.LocalDate;
import java.util.UUID;

/**
 * JSON representation of a single user. Separate from the model so the API contract does not change when the model
 * does (for example, the {@code flags} relationship is not exposed).
 */
public record GetUserResponse(UUID id, String login, String displayName, LocalDate registeredOn, UserRole role) {

    public static GetUserResponse from(User user) {
        return new GetUserResponse(
                user.getId(),
                user.getLogin(),
                user.getDisplayName(),
                user.getRegisteredOn(),
                user.getRole()
        );
    }

}
