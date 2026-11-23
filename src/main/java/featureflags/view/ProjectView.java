package featureflags.view;

import featureflags.exception.NotFoundException;
import featureflags.model.FeatureFlag;
import featureflags.model.Project;
import featureflags.service.FeatureFlagService;
import featureflags.service.ProjectService;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@Named
@ViewScoped
public class ProjectView implements Serializable {

    @Inject
    private ProjectService projectService;

    @Inject
    private FeatureFlagService featureFlagService;

    @Getter
    @Setter
    private UUID id;

    @Getter
    private Project project;

    private List<FeatureFlag> flags;

    public void init() throws IOException {
        try {
            if (id == null) {
                throw new NotFoundException();
            }
            project = projectService.find(id);
        } catch (NotFoundException e) {
            FacesContext context = FacesContext.getCurrentInstance();
            context.getExternalContext().responseSendError(HttpServletResponse.SC_NOT_FOUND, "Project not found");
            context.responseComplete();
        }
    }

    public List<FeatureFlag> getFlags() {
        if (flags == null) {
            flags = featureFlagService.findAllByProject(id);
        }
        return flags;
    }

    public void deleteFlagAction(FeatureFlag flag) {
        featureFlagService.delete(flag.getId());
        flags = null;
    }

}
