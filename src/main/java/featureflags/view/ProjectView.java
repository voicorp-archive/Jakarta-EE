package featureflags.view;

import featureflags.exception.NotFoundException;
import featureflags.model.FeatureFlag;
import featureflags.model.FlagFilter;
import featureflags.model.FlagPurpose;
import featureflags.model.Project;
import featureflags.model.User;
import featureflags.security.SecurityRoles;
import featureflags.service.FeatureFlagService;
import featureflags.service.ProjectService;
import featureflags.service.UserService;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.security.enterprise.SecurityContext;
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

    @Inject
    private UserService userService;

    @Inject
    private SecurityContext securityContext;

    @Getter
    @Setter
    private UUID id;

    @Getter
    private Project project;

    @Getter
    private FlagFilter filter = new FlagFilter();

    private List<FeatureFlag> flags;

    private List<User> users;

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
            flags = featureFlagService.findAllByProject(id, filter);
        }
        return flags;
    }

    public List<User> getUsers() {
        if (users == null && securityContext.isCallerInRole(SecurityRoles.ADMIN)) {
            users = userService.findAll();
        }
        return users;
    }

    public FlagPurpose[] getPurposes() {
        return FlagPurpose.values();
    }

    public void filterAction() {
        flags = null;
    }

    public void deleteFlagAction(FeatureFlag flag) {
        featureFlagService.delete(flag.getId());
        flags = null;
    }

}
