package featureflags.service;

import featureflags.model.Project;
import featureflags.repository.FeatureFlagRepository;
import featureflags.repository.ProjectRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.ClientErrorException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class ProjectService {

    @Inject
    private ProjectRepository projectRepository;

    @Inject
    private FeatureFlagRepository featureFlagRepository;

    @Transactional
    public List<Project> findAll() {
        return projectRepository.findAll();
    }

    @Transactional
    public Project find(UUID id) {
        return projectRepository.find(id).orElseThrow(NotFoundException::new);
    }

    @Transactional
    public void create(Project project) {
        if (projectRepository.find(project.getId()).isPresent()) {
            throw new ClientErrorException(Response.Status.CONFLICT);
        }
        projectRepository.create(project);
    }

    @Transactional
    public void update(Project project) {
        find(project.getId());
        projectRepository.update(project);
    }

    @Transactional
    public void delete(UUID id) {
        Project project = find(id);
        featureFlagRepository.findAllByProject(project).forEach(featureFlagRepository::delete);
        projectRepository.delete(project);
    }

}
