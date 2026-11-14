package featureflags.dto;

public record RegisterUserRequest(String login, String displayName, String password) {
}
