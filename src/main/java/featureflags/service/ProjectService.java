package featureflags.service;

import featureflags.exception.NotAllowedException;
import featureflags.exception.NotFoundException;
import featureflags.model.FeatureFlag;
import featureflags.model.Project;
import featureflags.repository.ProjectRepository;
import featureflags.security.SecurityRoles;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.security.enterprise.SecurityContext;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;

@ApplicationScoped
public class ProjectService {

    @Inject
    private ProjectRepository projectRepository;

    @Inject
    private SecurityContext securityContext;

    @Transactional
    public List<Project> findAll() {
        checkRoleOrThrow(SecurityRoles.ADMIN, SecurityRoles.USER);
        return projectRepository.findAll();
    }

    @Transactional
    public Project find(UUID id) {
        checkRoleOrThrow(SecurityRoles.ADMIN, SecurityRoles.USER);
        return projectRepository.find(id).orElseThrow(NotFoundException::new);
    }

    @Transactional
    public void create(Project project) {
        checkRoleOrThrow(SecurityRoles.ADMIN);
        projectRepository.create(project);
    }

    @Transactional
    public boolean replace(Project project) {
        checkRoleOrThrow(SecurityRoles.ADMIN);
        Optional<Project> found = projectRepository.find(project.getId());
        if (found.isEmpty()) {
            projectRepository.create(project);
            return false;
        }
        Project existing = found.get();
        existing.setName(project.getName());
        existing.setDescription(project.getDescription());
        existing.setArchived(project.isArchived());
        return true;
    }

    @Transactional
    public void update(Project project) {
        checkRoleOrThrow(SecurityRoles.ADMIN);
        find(project.getId());
        projectRepository.update(project);
    }

    @Transactional
    public void delete(UUID id) {
        checkRoleOrThrow(SecurityRoles.ADMIN);
        Project project = find(id);
        for (FeatureFlag flag : project.getFlags()) {
            if (flag.getOwner() != null) {
                flag.getOwner().getFlags().remove(flag);
            }
        }
        projectRepository.delete(project);
    }

    private void checkRoleOrThrow(String... roles) {
        if (Stream.of(roles).noneMatch(securityContext::isCallerInRole)) {
            throw new NotAllowedException();
        }
    }

}
