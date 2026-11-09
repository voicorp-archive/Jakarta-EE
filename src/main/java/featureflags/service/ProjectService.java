package featureflags.service;

import featureflags.exception.NotFoundException;
import featureflags.model.FeatureFlag;
import featureflags.model.Project;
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
        find(project.getId());
        projectRepository.update(project);
    }

    @Transactional
    public void delete(UUID id) {
        Project project = find(id);
        for (FeatureFlag flag : project.getFlags()) {
            if (flag.getOwner() != null) {
                flag.getOwner().getFlags().remove(flag);
            }
        }
        projectRepository.delete(project);
    }

}
