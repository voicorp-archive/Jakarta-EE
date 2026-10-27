package featureflags.converter;

import featureflags.model.Project;
import featureflags.service.ProjectService;
import jakarta.enterprise.context.Dependent;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;

import java.util.UUID;

@Dependent
@FacesConverter(forClass = Project.class, managed = true)
public class ProjectConverter implements Converter<Project> {

    @Inject
    private ProjectService projectService;

    @Override
    public Project getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        return projectService.find(UUID.fromString(value));
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Project value) {
        if (value == null) {
            return "";
        }
        return value.getId().toString();
    }

}
