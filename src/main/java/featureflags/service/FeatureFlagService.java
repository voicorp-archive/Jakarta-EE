package featureflags.service;

import featureflags.exception.NotFoundException;
import featureflags.model.FeatureFlag;
import featureflags.repository.FeatureFlagRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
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
    public void create(FeatureFlag flag) {
        featureFlagRepository.create(flag);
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
