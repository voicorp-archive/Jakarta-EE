package featureflags.service;

import featureflags.exception.ConflictException;
import featureflags.exception.InvalidDataException;
import featureflags.exception.NotAllowedException;
import featureflags.exception.NotFoundException;
import featureflags.model.User;
import featureflags.model.UserRole;
import featureflags.repository.AvatarRepository;
import featureflags.repository.UserRepository;
import featureflags.security.SecurityRoles;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.security.enterprise.SecurityContext;
import jakarta.security.enterprise.identitystore.Pbkdf2PasswordHash;
import jakarta.transaction.Transactional;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;

@ApplicationScoped
public class UserService {

    @Inject
    private UserRepository userRepository;

    @Inject
    private AvatarRepository avatarRepository;

    @Inject
    private SecurityContext securityContext;

    @Inject
    private Pbkdf2PasswordHash passwordHash;

    @Transactional
    public List<User> findAll() {
        checkRoleOrThrow(SecurityRoles.ADMIN);
        return userRepository.findAll();
    }

    @Transactional
    public User find(UUID id) {
        User user = userRepository.find(id).orElseThrow(NotFoundException::new);
        checkAdminOrOwnerOrThrow(user);
        return user;
    }

    @Transactional
    public List<String> findOtherLogins() {
        checkRoleOrThrow(SecurityRoles.ADMIN, SecurityRoles.USER);
        String current = securityContext.getCallerPrincipal().getName();
        return userRepository.findAll().stream()
                .map(User::getLogin)
                .filter(login -> !login.equals(current))
                .toList();
    }

    @Transactional
    public User findCurrent() {
        checkRoleOrThrow(SecurityRoles.ADMIN, SecurityRoles.USER);
        return userRepository.findByLogin(securityContext.getCallerPrincipal().getName()).orElseThrow(NotFoundException::new);
    }

    @Transactional
    public User register(String login, String displayName, String password) {
        if (login == null || login.isBlank() || password == null || password.isEmpty()) {
            throw new InvalidDataException();
        }
        if (userRepository.findByLogin(login).isPresent()) {
            throw new ConflictException();
        }
        User user = User.builder()
                .id(UUID.randomUUID())
                .login(login)
                .displayName(displayName)
                .registeredOn(LocalDate.now())
                .role(UserRole.USER)
                .password(passwordHash.generate(password.toCharArray()))
                .build();
        userRepository.create(user);
        return user;
    }

    @Transactional
    public boolean replace(User user) {
        checkRoleOrThrow(SecurityRoles.ADMIN);
        Optional<User> existing = userRepository.find(user.getId());
        if (existing.isEmpty()) {
            userRepository.create(user);
            return false;
        }
        existing.get().setLogin(user.getLogin());
        existing.get().setDisplayName(user.getDisplayName());
        existing.get().setRole(user.getRole());
        return true;
    }

    @Transactional
    public void delete(UUID id) throws IOException {
        checkRoleOrThrow(SecurityRoles.ADMIN);
        User user = userRepository.find(id).orElseThrow(NotFoundException::new);
        user.getFlags().forEach(flag -> flag.setOwner(null));
        userRepository.delete(user);
        avatarRepository.delete(id);
    }

    private void checkRoleOrThrow(String... roles) {
        if (Stream.of(roles).noneMatch(securityContext::isCallerInRole)) {
            throw new NotAllowedException();
        }
    }

    private void checkAdminOrOwnerOrThrow(User owner) {
        if (securityContext.isCallerInRole(SecurityRoles.ADMIN)) {
            return;
        }
        if (securityContext.isCallerInRole(SecurityRoles.USER)
                && owner != null
                && Objects.equals(owner.getLogin(), securityContext.getCallerPrincipal().getName())) {
            return;
        }
        throw new NotAllowedException();
    }

}
