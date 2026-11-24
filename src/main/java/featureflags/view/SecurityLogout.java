package featureflags.view;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.security.enterprise.identitystore.openid.OpenIdContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;

@Named
@RequestScoped
public class SecurityLogout {

    @Inject
    private HttpServletRequest request;

    @Inject
    private OpenIdContext openIdContext;

    @Getter
    private String providerLogoutUrl;

    public void logoutAction() throws ServletException {
        providerLogoutUrl = openIdContext.getProviderMetadata().getString("end_session_endpoint")
                + "?id_token_hint=" + openIdContext.getIdentityToken().getToken()
                + "&post_logout_redirect_uri=http://localhost:9080/";
        request.logout();
        FacesContext.getCurrentInstance().responseComplete();
    }

}
