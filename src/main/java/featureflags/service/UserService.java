package featureflags.service;

import featureflags.exception.NotFoundException;
import featureflags.model.User;
import featureflags.repository.AvatarRepository;
import featureflags.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final AvatarRepository avatarRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User find(UUID id) {
        return userRepository.find(id).orElseThrow(NotFoundException::new);
    }

    public void create(User user) {
        userRepository.create(user);
    }

    public void delete(UUID id) throws IOException {
        if (!userRepository.delete(id)) {
            throw new NotFoundException();
        }
        avatarRepository.delete(id);
    }

}
