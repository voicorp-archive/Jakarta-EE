package featureflags.service;

import featureflags.exception.ConflictException;
import featureflags.exception.NotFoundException;
import featureflags.repository.AvatarRepository;
import featureflags.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.util.UUID;

@RequiredArgsConstructor
public class AvatarService {

    private final UserRepository userRepository;

    private final AvatarRepository avatarRepository;

    public byte[] find(UUID userId) throws IOException {
        return avatarRepository.find(userId).orElseThrow(NotFoundException::new);
    }

    public void create(UUID userId, byte[] avatar) throws IOException {
        if (userRepository.find(userId).isEmpty()) {
            throw new NotFoundException();
        }
        if (!avatarRepository.create(userId, avatar)) {
            throw new ConflictException();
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
