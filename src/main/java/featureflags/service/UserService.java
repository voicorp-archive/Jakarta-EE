package featureflags.service;

import featureflags.model.User;
import featureflags.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Business operations on users.
 */
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public Optional<User> find(UUID id) {
        return userRepository.find(id);
    }

    public void create(User user) {
        userRepository.create(user);
    }

}
