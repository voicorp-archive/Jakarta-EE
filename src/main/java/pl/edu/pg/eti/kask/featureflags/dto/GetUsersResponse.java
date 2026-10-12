package pl.edu.pg.eti.kask.featureflags.dto;

import pl.edu.pg.eti.kask.featureflags.model.User;

import java.util.List;
import java.util.UUID;

/**
 * JSON representation of the user list. Each entry is a short summary; details are available at the user's URL.
 */
public record GetUsersResponse(List<Item> users) {

    public record Item(UUID id, String login) {
    }

    public static GetUsersResponse from(List<User> users) {
        return new GetUsersResponse(users.stream()
                .map(user -> new Item(user.getId(), user.getLogin()))
                .toList());
    }

}
