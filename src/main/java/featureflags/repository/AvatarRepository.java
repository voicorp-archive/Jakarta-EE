package featureflags.repository;

import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.UUID;

/**
 * Avatars stored as {@code <userId>.png} files in the configured directory.
 */
@RequiredArgsConstructor
public class AvatarRepository {

    private final Path directory;

    public Optional<byte[]> find(UUID userId) throws IOException {
        Path file = file(userId);
        return Files.exists(file) ? Optional.of(Files.readAllBytes(file)) : Optional.empty();
    }

    /**
     * @return {@code false} if the avatar already exists
     */
    public boolean create(UUID userId, byte[] avatar) throws IOException {
        Path file = file(userId);
        if (Files.exists(file)) {
            return false;
        }
        Files.createDirectories(directory);
        Files.write(file, avatar);
        return true;
    }

    /**
     * @return {@code false} if there is no avatar to overwrite
     */
    public boolean update(UUID userId, byte[] avatar) throws IOException {
        Path file = file(userId);
        if (!Files.exists(file)) {
            return false;
        }
        Files.write(file, avatar);
        return true;
    }

    /**
     * @return {@code false} if there is no avatar to delete
     */
    public boolean delete(UUID userId) throws IOException {
        return Files.deleteIfExists(file(userId));
    }

    private Path file(UUID userId) {
        return directory.resolve(userId + ".png");
    }

}
