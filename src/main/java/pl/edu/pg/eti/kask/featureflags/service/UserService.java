package pl.edu.pg.eti.kask.featureflags.service;

import pl.edu.pg.eti.kask.featureflags.exception.AlreadyExistsException;
import pl.edu.pg.eti.kask.featureflags.model.User;
import pl.edu.pg.eti.kask.featureflags.repository.UserRepository;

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
        if (!userRepository.create(user)) {
            throw new AlreadyExistsException("User %s already exists".formatted(user.getId()));
        }
    }

}
