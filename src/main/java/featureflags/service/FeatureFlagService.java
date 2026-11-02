package featureflags.service;

import featureflags.exception.ConflictException;
import featureflags.exception.NotFoundException;
import featureflags.model.FeatureFlag;
import featureflags.repository.FeatureFlagRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class FeatureFlagService {

    @Inject
    private FeatureFlagRepository featureFlagRepository;

    @Inject
    private ProjectService projectService;

    @Transactional
    public List<FeatureFlag> findAll() {
        return featureFlagRepository.findAll();
    }

    @Transactional
    public List<FeatureFlag> findAllByProject(UUID projectId) {
        return featureFlagRepository.findAllByProject(projectService.find(projectId));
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
        featureFlagRepository.create(flag);
    }

    @Transactional
    public boolean replace(FeatureFlag flag) {
        Optional<FeatureFlag> existing = featureFlagRepository.find(flag.getId());
        if (existing.isEmpty()) {
            featureFlagRepository.create(flag);
            return false;
        }
        if (!existing.get().getProject().equals(flag.getProject())) {
            throw new ConflictException();
        }
        featureFlagRepository.update(flag);
        return true;
    }

    @Transactional
    public void update(FeatureFlag flag) {
        find(flag.getId());
        featureFlagRepository.update(flag);
    }

    @Transactional
    public void delete(UUID id) {
        featureFlagRepository.delete(find(id));
    }

}
