package featureflags.view;

import featureflags.exception.ConflictException;
import featureflags.exception.NotAllowedException;
import featureflags.exception.NotFoundException;
import featureflags.model.FeatureFlag;
import featureflags.model.FlagPurpose;
import featureflags.model.Project;
import featureflags.model.User;
import featureflags.security.SecurityRoles;
import featureflags.service.FeatureFlagService;
import featureflags.service.ProjectService;
import featureflags.service.UserService;
import jakarta.faces.application.FacesMessage;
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
public class FlagEdit implements Serializable {

    @Inject
    private FeatureFlagService featureFlagService;

    @Inject
    private ProjectService projectService;

    @Inject
    private UserService userService;

    @Inject
    private SecurityContext securityContext;

    @Getter
    @Setter
    private UUID id;

    @Getter
    private FeatureFlag flag;

    @Getter
    private FeatureFlag current;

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
            if (securityContext.isCallerInRole(SecurityRoles.ADMIN)) {
                users = userService.findAll();
            }
        } catch (NotFoundException e) {
            FacesContext context = FacesContext.getCurrentInstance();
            context.getExternalContext().responseSendError(HttpServletResponse.SC_NOT_FOUND, "Flag not found");
            context.responseComplete();
        } catch (NotAllowedException e) {
            FacesContext context = FacesContext.getCurrentInstance();
            context.getExternalContext().responseSendError(HttpServletResponse.SC_FORBIDDEN, "Not your flag");
            context.responseComplete();
        }
    }

    public FlagPurpose[] getPurposes() {
        return FlagPurpose.values();
    }

    public String saveAction() {
        try {
            featureFlagService.update(flag);
            return "/flag/flag_view.xhtml?faces-redirect=true&id=" + id;
        } catch (ConflictException e) {
            current = featureFlagService.find(id);
            flag.setVersion(current.getVersion());
            FacesContext context = FacesContext.getCurrentInstance();
            String message = context.getApplication().getResourceBundle(context, "messages").getString("flag.conflict");
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, message, null));
            return null;
        }
    }

}
