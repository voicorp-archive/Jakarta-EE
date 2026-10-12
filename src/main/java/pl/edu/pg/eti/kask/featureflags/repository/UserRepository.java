package pl.edu.pg.eti.kask.featureflags.repository;

import pl.edu.pg.eti.kask.featureflags.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Stores users in application memory. One instance is shared by all requests, which run on different threads, so the
 * storage is a {@link ConcurrentHashMap}. Users are copied on the way in and out so callers can never modify stored
 * state without going through the repository.
 */
public class UserRepository {

    private final Map<UUID, User> users = new ConcurrentHashMap<>();

    public List<User> findAll() {
        return users.values().stream()
                .map(UserRepository::copy)
                .toList();
    }

    public Optional<User> find(UUID id) {
        return Optional.ofNullable(users.get(id)).map(UserRepository::copy);
    }

    public void create(User user) {
        users.put(user.getId(), copy(user));
    }

    private static User copy(User user) {
        return user.toBuilder()
                .flags(new ArrayList<>(user.getFlags()))
                .build();
    }

}
