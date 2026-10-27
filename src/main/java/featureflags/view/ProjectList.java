package featureflags.view;

import featureflags.model.Project;
import featureflags.service.ProjectService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.List;

@Named
@RequestScoped
public class ProjectList {

    @Inject
    private ProjectService projectService;

    private List<Project> projects;

    public List<Project> getProjects() {
        if (projects == null) {
            projects = projectService.findAll();
        }
        return projects;
    }

    public String deleteAction(Project project) {
        projectService.delete(project.getId());
        return "/project/project_list.xhtml?faces-redirect=true";
    }

}
