package featureflags.view;

import featureflags.model.Project;
import featureflags.service.ProjectService;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class ProjectList implements Serializable {

    @Inject
    private ProjectService projectService;

    private List<Project> projects;

    public List<Project> getProjects() {
        if (projects == null) {
            projects = projectService.findAll();
        }
        return projects;
    }

    public void deleteAction(Project project) {
        projectService.delete(project.getId());
        projects = null;
    }

}
