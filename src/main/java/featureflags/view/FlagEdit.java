package featureflags.view;

import featureflags.exception.NotFoundException;
import featureflags.model.FeatureFlag;
import featureflags.model.FlagPurpose;
import featureflags.model.Project;
import featureflags.model.User;
import featureflags.service.FeatureFlagService;
import featureflags.service.ProjectService;
import featureflags.service.UserService;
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
public class FlagEdit implements Serializable {

    @Inject
    private FeatureFlagService featureFlagService;

    @Inject
    private ProjectService projectService;

    @Inject
    private UserService userService;

    @Getter
    @Setter
    private UUID id;

    @Getter
    private FeatureFlag flag;

    @Getter
    private List<Project> projects;

    @Getter
    private List<User> users;

    public void init() throws IOException {
        try {
            if (id == null) {
                throw new NotFoundException();
            }
            flag = featureFlagService.find(id);
            projects = projectService.findAll();
            users = userService.findAll();
        } catch (NotFoundException e) {
            FacesContext context = FacesContext.getCurrentInstance();
            context.getExternalContext().responseSendError(HttpServletResponse.SC_NOT_FOUND, "Flag not found");
            context.responseComplete();
        }
    }

    public FlagPurpose[] getPurposes() {
        return FlagPurpose.values();
    }

    public String saveAction() {
        featureFlagService.update(flag);
        return "/flag/flag_view.xhtml?faces-redirect=true&id=" + id;
    }

}
