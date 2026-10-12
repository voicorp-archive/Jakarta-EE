package featureflags.repository;

import featureflags.model.User;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Users in application memory. Shared by all requests (threads), hence {@link ConcurrentHashMap}.
 */
public class UserRepository {

    private final Map<UUID, User> users = new ConcurrentHashMap<>();

    public List<User> findAll() {
        return List.copyOf(users.values());
    }

    public Optional<User> find(UUID id) {
        return Optional.ofNullable(users.get(id));
    }

    public void create(User user) {
        users.put(user.getId(), user);
    }

}
