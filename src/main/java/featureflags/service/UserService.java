package featureflags.service;

import featureflags.exception.NotFoundException;
import featureflags.model.User;
import featureflags.repository.AvatarRepository;
import featureflags.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class UserService {

    @Inject
    private UserRepository userRepository;

    @Inject
    private AvatarRepository avatarRepository;

    @Transactional
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Transactional
    public User find(UUID id) {
        return userRepository.find(id).orElseThrow(NotFoundException::new);
    }

    @Transactional
    public void create(User user) {
        userRepository.create(user);
    }

    @Transactional
    public boolean replace(User user) {
        Optional<User> existing = userRepository.find(user.getId());
        if (existing.isEmpty()) {
            userRepository.create(user);
            return false;
        }
        existing.get().setLogin(user.getLogin());
        existing.get().setDisplayName(user.getDisplayName());
        existing.get().setRole(user.getRole());
        return true;
    }

    @Transactional
    public void delete(UUID id) throws IOException {
        User user = find(id);
        user.getFlags().forEach(flag -> flag.setOwner(null));
        userRepository.delete(user);
        avatarRepository.delete(id);
    }

}
