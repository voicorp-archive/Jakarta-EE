package pl.edu.pg.eti.kask.featureflags.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import pl.edu.pg.eti.kask.featureflags.exception.AlreadyExistsException;
import pl.edu.pg.eti.kask.featureflags.exception.InvalidDataException;
import pl.edu.pg.eti.kask.featureflags.exception.NotFoundException;
import pl.edu.pg.eti.kask.featureflags.model.User;
import pl.edu.pg.eti.kask.featureflags.repository.AvatarRepository;
import pl.edu.pg.eti.kask.featureflags.repository.UserRepository;

import java.nio.file.Path;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AvatarServiceTest {

    private static final byte[] PNG_A = {(byte) 0x89, 'P', 'N', 'G', '\r', '\n', 0x1A, '\n', 'A'};

    private static final byte[] PNG_B = {(byte) 0x89, 'P', 'N', 'G', '\r', '\n', 0x1A, '\n', 'B'};

    private final UUID userId = UUID.randomUUID();

    private AvatarService service;

    @BeforeEach
    void setUp(@TempDir Path directory) {
        UserRepository users = new UserRepository();
        users.create(User.builder().id(userId).login("alice").build());
        service = new AvatarService(users, new AvatarRepository(directory));
    }

    @Test
    void createsOverwritesAndDeletesAvatar() {
        service.create(userId, PNG_A);
        assertArrayEquals(PNG_A, service.find(userId));

        service.update(userId, PNG_B);
        assertArrayEquals(PNG_B, service.find(userId));

        service.delete(userId);
        assertThrows(NotFoundException.class, () -> service.find(userId));
    }

    @Test
    void refusesSecondUpload() {
        service.create(userId, PNG_A);
        assertThrows(AlreadyExistsException.class, () -> service.create(userId, PNG_B));
    }

    @Test
    void refusesOverwriteAndDeleteWithoutAvatar() {
        assertThrows(NotFoundException.class, () -> service.update(userId, PNG_A));
        assertThrows(NotFoundException.class, () -> service.delete(userId));
    }

    @Test
    void refusesUnknownUser() {
        assertThrows(NotFoundException.class, () -> service.create(UUID.randomUUID(), PNG_A));
    }

    @Test
    void refusesNonPngData() {
        assertThrows(InvalidDataException.class, () -> service.create(userId, "text".getBytes()));
    }

}
