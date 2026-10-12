package featureflags.service;

import featureflags.model.User;
import featureflags.repository.AvatarRepository;
import featureflags.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final AvatarRepository avatarRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public Optional<User> find(UUID id) {
        return userRepository.find(id);
    }

    public void create(User user) {
        userRepository.create(user);
    }

    public boolean delete(UUID id) throws IOException {
        if (!userRepository.delete(id)) {
            return false;
        }
        avatarRepository.delete(id);
        return true;
    }

}
