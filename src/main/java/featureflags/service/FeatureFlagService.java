package featureflags.service;

import featureflags.exception.ConflictException;
import featureflags.exception.NotAllowedException;
import featureflags.exception.NotFoundException;
import featureflags.interceptor.LogOperation;
import featureflags.model.FeatureFlag;
import featureflags.model.FlagFilter;
import featureflags.model.Project;
import featureflags.model.User;
import featureflags.repository.FeatureFlagRepository;
import featureflags.security.SecurityRoles;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.OptimisticLockException;
import jakarta.security.enterprise.SecurityContext;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;

@ApplicationScoped
public class FeatureFlagService {

    @Inject
    private FeatureFlagRepository featureFlagRepository;

    @Inject
    private ProjectService projectService;

    @Inject
    private UserService userService;

    @Inject
    private SecurityContext securityContext;

    @Transactional
    public List<FeatureFlag> findAll() {
        checkRoleOrThrow(SecurityRoles.ADMIN, SecurityRoles.USER);
        if (securityContext.isCallerInRole(SecurityRoles.ADMIN)) {
            return featureFlagRepository.findAll();
        }
        return featureFlagRepository.findAllByOwnerLogin(securityContext.getCallerPrincipal().getName());
    }

    @Transactional
    public List<FeatureFlag> findAllByProject(UUID projectId, FlagFilter filter) {
        Project project = projectService.find(projectId);
        String ownerLogin = securityContext.isCallerInRole(SecurityRoles.ADMIN)
                ? null
                : securityContext.getCallerPrincipal().getName();
        return featureFlagRepository.findAllByProject(project, ownerLogin, filter);
    }

    @Transactional
    public FeatureFlag find(UUID id) {
        checkRoleOrThrow(SecurityRoles.ADMIN, SecurityRoles.USER);
        FeatureFlag flag = featureFlagRepository.find(id).orElseThrow(NotFoundException::new);
        checkAdminOrOwnerOrThrow(flag.getOwner());
        return flag;
    }

    @Transactional
    public FeatureFlag find(UUID projectId, UUID id) {
        FeatureFlag flag = find(id);
        if (!flag.getProject().getId().equals(projectId)) {
            throw new NotFoundException();
        }
        return flag;
    }

    @Transactional
    @LogOperation("create")
    public void create(FeatureFlag flag) {
        checkRoleOrThrow(SecurityRoles.ADMIN, SecurityRoles.USER);
        Project project = projectService.find(flag.getProject().getId());
        // Look the owner up before the new flag is added to any collection: the query flushes the persistence
        // context, which would fail on a not yet persisted flag.
        User owner = securityContext.isCallerInRole(SecurityRoles.ADMIN) && flag.getOwner() != null
                ? userService.find(flag.getOwner().getId())
                : userService.findCurrent();
        flag.setProject(project);
        project.getFlags().add(flag);
        flag.setOwner(owner);
        owner.getFlags().add(flag);
        featureFlagRepository.create(flag);
    }

    @Transactional
    public boolean replace(FeatureFlag flag) {
        checkRoleOrThrow(SecurityRoles.ADMIN, SecurityRoles.USER);
        Optional<FeatureFlag> found = featureFlagRepository.find(flag.getId());
        if (found.isEmpty()) {
            create(flag);
            return false;
        }
        FeatureFlag existing = found.get();
        checkAdminOrOwnerOrThrow(existing.getOwner());
        if (!existing.getProject().equals(flag.getProject())) {
            throw new ConflictException();
        }
        existing.setKey(flag.getKey());
        existing.setDescription(flag.getDescription());
        existing.setEnabled(flag.isEnabled());
        existing.setPurpose(flag.getPurpose());
        existing.setReviewOn(flag.getReviewOn());
        return true;
    }

    @Transactional
    @LogOperation("update")
    public void update(FeatureFlag flag) {
        FeatureFlag existing = find(flag.getId());
        Project oldProject = existing.getProject();
        Project newProject = projectService.find(flag.getProject().getId());
        flag.setProject(newProject);
        User oldOwner = existing.getOwner();
        User newOwner = flag.getOwner() == null ? null : userService.find(flag.getOwner().getId());
        if (!Objects.equals(oldOwner, newOwner) && !securityContext.isCallerInRole(SecurityRoles.ADMIN)) {
            throw new NotAllowedException();
        }
        flag.setOwner(newOwner);
        try {
            featureFlagRepository.update(flag);
        } catch (OptimisticLockException e) {
            throw new ConflictException();
        }
        if (!Objects.equals(oldOwner, newOwner)) {
            if (oldOwner != null) {
                oldOwner.getFlags().remove(existing);
            }
            if (newOwner != null) {
                newOwner.getFlags().add(existing);
            }
        }
        if (!oldProject.equals(newProject)) {
            oldProject.getFlags().remove(existing);
            newProject.getFlags().add(existing);
        }
    }

    @Transactional
    @LogOperation("delete")
    public void delete(UUID id) {
        FeatureFlag flag = find(id);
        flag.getProject().getFlags().remove(flag);
        if (flag.getOwner() != null) {
            flag.getOwner().getFlags().remove(flag);
        }
        featureFlagRepository.delete(flag);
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
