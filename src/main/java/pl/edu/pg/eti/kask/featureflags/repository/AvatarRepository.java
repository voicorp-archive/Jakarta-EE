package pl.edu.pg.eti.kask.featureflags.repository;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Optional;
import java.util.UUID;

/**
 * Stores avatars as PNG files named {@code <userId>.png} in a configured directory. Each operation relies on a single
 * atomic file system call (create-new, write-existing, delete-if-exists), so concurrent requests cannot both create the
 * same avatar.
 */
public class AvatarRepository {

    private final Path directory;

    public AvatarRepository(Path directory) {
        this.directory = directory;
        try {
            Files.createDirectories(directory);
        } catch (IOException ex) {
            throw new UncheckedIOException("Cannot create avatar directory " + directory, ex);
        }
    }

    public Optional<byte[]> find(UUID userId) {
        try {
            return Optional.of(Files.readAllBytes(path(userId)));
        } catch (NoSuchFileException ex) {
            return Optional.empty();
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
    }

    /**
     * @return {@code false} if the avatar already exists
     */
    public boolean create(UUID userId, byte[] avatar) {
        try {
            Files.write(path(userId), avatar, StandardOpenOption.CREATE_NEW);
            return true;
        } catch (FileAlreadyExistsException ex) {
            return false;
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
    }

    /**
     * @return {@code false} if there is no avatar to overwrite
     */
    public boolean update(UUID userId, byte[] avatar) {
        try {
            Files.write(path(userId), avatar, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
            return true;
        } catch (NoSuchFileException ex) {
            return false;
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
    }

    /**
     * @return {@code false} if there was no avatar to delete
     */
    public boolean delete(UUID userId) {
        try {
            return Files.deleteIfExists(path(userId));
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
    }

    /**
     * The file name is built from a parsed {@link UUID}, so a client cannot inject paths such as {@code ../}.
     */
    private Path path(UUID userId) {
        return directory.resolve(userId + ".png");
    }

}
