package featureflags.service;

import featureflags.repository.AvatarRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.ClientErrorException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;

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

    public void create(UUID userId, byte[] avatar) throws IOException {
        userService.find(userId);
        if (!avatarRepository.create(userId, avatar)) {
            throw new ClientErrorException(Response.Status.CONFLICT);
        }
    }

    public void update(UUID userId, byte[] avatar) throws IOException {
        if (!avatarRepository.update(userId, avatar)) {
            throw new NotFoundException();
        }
    }

    public void delete(UUID userId) throws IOException {
        if (!avatarRepository.delete(userId)) {
            throw new NotFoundException();
        }
    }

}
