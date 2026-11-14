package featureflags.service;

import featureflags.exception.NotFoundException;
import featureflags.repository.AvatarRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.io.IOException;
import java.util.UUID;

@ApplicationScoped
public class AvatarService {

    @Inject
    private UserService userService;

    @Inject
    private AvatarRepository avatarRepository;

    public byte[] find(UUID userId) throws IOException {
        return avatarRepository.find(userId).orElseThrow(NotFoundException::new);
    }

    public boolean replace(UUID userId, byte[] avatar) throws IOException {
        userService.find(userId);
        return avatarRepository.replace(userId, avatar);
    }

    public void delete(UUID userId) throws IOException {
        userService.find(userId);
        if (!avatarRepository.delete(userId)) {
            throw new NotFoundException();
        }
    }

}
