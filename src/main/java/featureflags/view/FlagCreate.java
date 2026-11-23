package featureflags.view;

import featureflags.model.FeatureFlag;
import featureflags.model.FlagPurpose;
import featureflags.model.Project;
import featureflags.model.User;
import featureflags.security.SecurityRoles;
import featureflags.service.FeatureFlagService;
import featureflags.service.ProjectService;
import featureflags.service.UserService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.security.enterprise.SecurityContext;
import lombok.Getter;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@Named
@ViewScoped
public class FlagCreate implements Serializable {

    @Inject
    private FeatureFlagService featureFlagService;

    @Inject
    private ProjectService projectService;

    @Inject
    private UserService userService;

    @Inject
    private SecurityContext securityContext;

    @Getter
    private FeatureFlag flag;

    @Getter
    private List<Project> projects;

    @Getter
    private List<User> users;

    @PostConstruct
    public void init() {
        flag = new FeatureFlag();
        projects = projectService.findAll();
        if (securityContext.isCallerInRole(SecurityRoles.ADMIN)) {
            users = userService.findAll();
        }
    }

    public FlagPurpose[] getPurposes() {
        return FlagPurpose.values();
    }

    public String saveAction() {
        flag.setId(UUID.randomUUID());
        featureFlagService.create(flag);
        return "/project/project_view.xhtml?faces-redirect=true&id=" + flag.getProject().getId();
    }

}
