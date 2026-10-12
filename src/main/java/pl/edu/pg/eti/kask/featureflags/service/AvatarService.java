package pl.edu.pg.eti.kask.featureflags.service;

import pl.edu.pg.eti.kask.featureflags.exception.AlreadyExistsException;
import pl.edu.pg.eti.kask.featureflags.exception.InvalidDataException;
import pl.edu.pg.eti.kask.featureflags.exception.NotFoundException;
import pl.edu.pg.eti.kask.featureflags.repository.AvatarRepository;
import pl.edu.pg.eti.kask.featureflags.repository.UserRepository;

import java.util.Arrays;
import java.util.UUID;

/**
 * Business operations on user avatars. A user has at most one avatar, identified by the user's id.
 */
public class AvatarService {

    /**
     * First bytes of every PNG file.
     */
    private static final byte[] PNG_SIGNATURE = {(byte) 0x89, 'P', 'N', 'G', '\r', '\n', 0x1A, '\n'};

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
        requirePng(avatar);
        if (!avatarRepository.create(userId, avatar)) {
            throw new AlreadyExistsException("User %s already has an avatar".formatted(userId));
        }
    }

    /**
     * Overwrites an existing avatar.
     */
    public void update(UUID userId, byte[] avatar) {
        requireUser(userId);
        requirePng(avatar);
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

    private static void requirePng(byte[] avatar) {
        if (avatar.length < PNG_SIGNATURE.length
                || !Arrays.equals(avatar, 0, PNG_SIGNATURE.length, PNG_SIGNATURE, 0, PNG_SIGNATURE.length)) {
            throw new InvalidDataException("Avatar is not a PNG image");
        }
    }

}
