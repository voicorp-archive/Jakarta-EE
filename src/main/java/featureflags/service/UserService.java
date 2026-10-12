package featureflags.service;

import featureflags.model.User;
import featureflags.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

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
