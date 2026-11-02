package featureflags.service;

import featureflags.model.User;
import featureflags.repository.AvatarRepository;
import featureflags.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.ClientErrorException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;

import java.io.IOException;
import java.util.List;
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
        if (userRepository.find(user.getId()).isPresent()) {
            throw new ClientErrorException(Response.Status.CONFLICT);
        }
        userRepository.create(user);
    }

    @Transactional
    public void delete(UUID id) throws IOException {
        userRepository.delete(find(id));
        avatarRepository.delete(id);
    }

}
