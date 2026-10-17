package featureflags.repository;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.servlet.ServletContext;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class AvatarRepository {

    @Inject
    private ServletContext context;

    private Path directory;

    @PostConstruct
    void init() {
        directory = Path.of(context.getInitParameter("avatarDirectory"));
    }

    public Optional<byte[]> find(UUID userId) throws IOException {
        Path file = file(userId);
        return Files.exists(file) ? Optional.of(Files.readAllBytes(file)) : Optional.empty();
    }

    public boolean create(UUID userId, byte[] avatar) throws IOException {
        Path file = file(userId);
        if (Files.exists(file)) {
            return false;
        }
        Files.createDirectories(directory);
        Files.write(file, avatar);
        return true;
    }

    public boolean update(UUID userId, byte[] avatar) throws IOException {
        Path file = file(userId);
        if (!Files.exists(file)) {
            return false;
        }
        Files.write(file, avatar);
        return true;
    }

    public boolean delete(UUID userId) throws IOException {
        return Files.deleteIfExists(file(userId));
    }

    private Path file(UUID userId) {
        return directory.resolve(userId + ".png");
    }

}
