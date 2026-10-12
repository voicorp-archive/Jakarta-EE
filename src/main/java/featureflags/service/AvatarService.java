package featureflags.service;

import featureflags.repository.AvatarRepository;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

/**
 * A user has at most one avatar, identified by the user's id.
 */
@RequiredArgsConstructor
public class AvatarService {

    private final AvatarRepository avatarRepository;

    public Optional<byte[]> find(UUID userId) throws IOException {
        return avatarRepository.find(userId);
    }

    public boolean create(UUID userId, byte[] avatar) throws IOException {
        return avatarRepository.create(userId, avatar);
    }

    public boolean update(UUID userId, byte[] avatar) throws IOException {
        return avatarRepository.update(userId, avatar);
    }

    public boolean delete(UUID userId) throws IOException {
        return avatarRepository.delete(userId);
    }

}
