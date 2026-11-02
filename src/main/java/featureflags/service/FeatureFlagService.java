package featureflags.service;

import featureflags.model.FeatureFlag;
import featureflags.repository.FeatureFlagRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.ClientErrorException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;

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
    public FeatureFlag find(UUID projectId, UUID id) {
        FeatureFlag flag = find(id);
        if (!flag.getProject().getId().equals(projectId)) {
            throw new NotFoundException();
        }
        return flag;
    }

    @Transactional
    public void create(FeatureFlag flag) {
        if (featureFlagRepository.find(flag.getId()).isPresent()) {
            throw new ClientErrorException(Response.Status.CONFLICT);
        }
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
