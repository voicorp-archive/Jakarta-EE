package featureflags.service;

import featureflags.exception.NotFoundException;
import featureflags.model.Project;
import featureflags.repository.FeatureFlagRepository;
import featureflags.repository.ProjectRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;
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
        projectRepository.create(project);
    }

    @Transactional
    public boolean replace(Project project) {
        Optional<Project> existing = projectRepository.find(project.getId());
        if (existing.isEmpty()) {
            projectRepository.create(project);
            return false;
        }
        project.setCreatedOn(existing.get().getCreatedOn());
        projectRepository.update(project);
        return true;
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
