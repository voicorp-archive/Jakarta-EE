package featureflags.service;

import featureflags.exception.ConflictException;
import featureflags.exception.NotFoundException;
import featureflags.model.FeatureFlag;
import featureflags.model.Project;
import featureflags.model.User;
import featureflags.repository.FeatureFlagRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class FeatureFlagService {

    @Inject
    private FeatureFlagRepository featureFlagRepository;

    @Inject
    private ProjectService projectService;

    @Inject
    private UserService userService;

    @Transactional
    public List<FeatureFlag> findAll() {
        return featureFlagRepository.findAll();
    }

    @Transactional
    public List<FeatureFlag> findAllByProject(UUID projectId) {
        return projectService.find(projectId).getFlags();
    }

    @Transactional
    public FeatureFlag find(UUID id) {
        return featureFlagRepository.find(id).orElseThrow(NotFoundException::new);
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
    public void create(FeatureFlag flag) {
        Project project = projectService.find(flag.getProject().getId());
        flag.setProject(project);
        project.getFlags().add(flag);
        if (flag.getOwner() != null) {
            User owner = userService.find(flag.getOwner().getId());
            flag.setOwner(owner);
            owner.getFlags().add(flag);
        }
        featureFlagRepository.create(flag);
    }

    @Transactional
    public boolean replace(FeatureFlag flag) {
        Optional<FeatureFlag> found = featureFlagRepository.find(flag.getId());
        if (found.isEmpty()) {
            create(flag);
            return false;
        }
        FeatureFlag existing = found.get();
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
    public void update(FeatureFlag flag) {
        FeatureFlag existing = find(flag.getId());
        Project oldProject = existing.getProject();
        Project newProject = projectService.find(flag.getProject().getId());
        flag.setProject(newProject);
        User oldOwner = existing.getOwner();
        User newOwner = flag.getOwner() == null ? null : userService.find(flag.getOwner().getId());
        flag.setOwner(newOwner);
        featureFlagRepository.update(flag);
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
    public void delete(UUID id) {
        FeatureFlag flag = find(id);
        flag.getProject().getFlags().remove(flag);
        if (flag.getOwner() != null) {
            flag.getOwner().getFlags().remove(flag);
        }
        featureFlagRepository.delete(flag);
    }

}
