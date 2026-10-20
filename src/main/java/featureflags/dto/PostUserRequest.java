package featureflags.dto;

import featureflags.model.User;
import featureflags.model.UserRole;

import java.time.LocalDate;
import java.util.UUID;

public record PostUserRequest(String login, String displayName, UserRole role) {

    public User toUser(UUID id, LocalDate registeredOn) {
        return User.builder()
                .id(id)
                .login(login)
                .displayName(displayName)
                .registeredOn(registeredOn)
                .role(role)
                .build();
    }

}
