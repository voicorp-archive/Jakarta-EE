package pl.edu.pg.eti.kask.featureflags.service;

import pl.edu.pg.eti.kask.featureflags.repository.AvatarRepository;

import java.util.Optional;
import java.util.UUID;

/**
 * Business operations on avatars. A user has at most one avatar, identified by the user's id.
 */
public class AvatarService {

    private final AvatarRepository avatarRepository;

    public AvatarService(AvatarRepository avatarRepository) {
        this.avatarRepository = avatarRepository;
    }

    public Optional<byte[]> find(UUID userId) {
        return avatarRepository.find(userId);
    }

    /**
     * @return {@code false} if the user already has an avatar
     */
    public boolean create(UUID userId, byte[] avatar) {
        return avatarRepository.create(userId, avatar);
    }

    /**
     * @return {@code false} if the user has no avatar to overwrite
     */
    public boolean update(UUID userId, byte[] avatar) {
        return avatarRepository.update(userId, avatar);
    }

    /**
     * @return {@code false} if the user has no avatar to delete
     */
    public boolean delete(UUID userId) {
        return avatarRepository.delete(userId);
    }

}
