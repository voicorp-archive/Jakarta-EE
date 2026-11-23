package featureflags.view;

import featureflags.exception.NotAllowedException;
import featureflags.exception.NotFoundException;
import featureflags.model.FeatureFlag;
import featureflags.service.FeatureFlagService;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;
import java.io.Serializable;
import java.util.UUID;

@Named
@ViewScoped
public class FlagView implements Serializable {

    @Inject
    private FeatureFlagService featureFlagService;

    @Getter
    @Setter
    private UUID id;

    @Getter
    private FeatureFlag flag;

    public void init() throws IOException {
        try {
            if (id == null) {
                throw new NotFoundException();
            }
            flag = featureFlagService.find(id);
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

}
