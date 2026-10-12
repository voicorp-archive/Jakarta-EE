package pl.edu.pg.eti.kask.featureflags.service;

import pl.edu.pg.eti.kask.featureflags.exception.AlreadyExistsException;
import pl.edu.pg.eti.kask.featureflags.exception.NotFoundException;
import pl.edu.pg.eti.kask.featureflags.repository.AvatarRepository;
import pl.edu.pg.eti.kask.featureflags.repository.UserRepository;

import java.util.UUID;

/**
 * Business operations on user avatars. A user has at most one avatar, identified by the user's id.
 */
public class AvatarService {

    private final UserRepository userRepository;

    private final AvatarRepository avatarRepository;

    public AvatarService(UserRepository userRepository, AvatarRepository avatarRepository) {
        this.userRepository = userRepository;
        this.avatarRepository = avatarRepository;
    }

    public byte[] find(UUID userId) {
        requireUser(userId);
        return avatarRepository.find(userId)
                .orElseThrow(() -> new NotFoundException("User %s has no avatar".formatted(userId)));
    }

    /**
     * Uploads an avatar only if the user does not have one yet.
     */
    public void create(UUID userId, byte[] avatar) {
        requireUser(userId);
        if (!avatarRepository.create(userId, avatar)) {
            throw new AlreadyExistsException("User %s already has an avatar".formatted(userId));
        }
    }

    /**
     * Overwrites an existing avatar.
     */
    public void update(UUID userId, byte[] avatar) {
        requireUser(userId);
        if (!avatarRepository.update(userId, avatar)) {
            throw new NotFoundException("User %s has no avatar".formatted(userId));
        }
    }

    public void delete(UUID userId) {
        requireUser(userId);
        if (!avatarRepository.delete(userId)) {
            throw new NotFoundException("User %s has no avatar".formatted(userId));
        }
    }

    private void requireUser(UUID userId) {
        if (!userRepository.exists(userId)) {
            throw new NotFoundException("User %s does not exist".formatted(userId));
        }
    }

}
