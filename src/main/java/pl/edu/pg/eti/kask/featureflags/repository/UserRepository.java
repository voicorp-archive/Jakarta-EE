package pl.edu.pg.eti.kask.featureflags.repository;

import pl.edu.pg.eti.kask.featureflags.model.User;

import java.util.ArrayList;
import java.util.Comparator;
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
                .sorted(Comparator.comparing(User::getLogin))
                .toList();
    }

    public Optional<User> find(UUID id) {
        return Optional.ofNullable(users.get(id)).map(UserRepository::copy);
    }

    public boolean exists(UUID id) {
        return users.containsKey(id);
    }

    /**
     * @return {@code false} if a user with the same id is already stored
     */
    public boolean create(User user) {
        return users.putIfAbsent(user.getId(), copy(user)) == null;
    }

    private static User copy(User user) {
        return user.toBuilder()
                .flags(new ArrayList<>(user.getFlags()))
                .build();
    }

}
