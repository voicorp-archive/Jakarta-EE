package featureflags.security;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.security.enterprise.authentication.mechanism.http.OpenIdAuthenticationMechanismDefinition;
import jakarta.security.enterprise.authentication.mechanism.http.openid.ClaimsDefinition;
import jakarta.security.enterprise.authentication.mechanism.http.openid.LogoutDefinition;

@ApplicationScoped
@OpenIdAuthenticationMechanismDefinition(
        clientId = "feature-flag-manager",
        clientSecret = "feature-flag-manager-secret",
        providerURI = "http://localhost:8089",
        redirectURI = "${baseURL}/callback",
        redirectToOriginalResource = true,
        scope = {"openid", "profile"},
        claimsDefinition = @ClaimsDefinition(
                callerNameClaim = "sub",
                callerGroupsClaim = "groups"
        ),
        logout = @LogoutDefinition(
                notifyProvider = false,
                redirectURI = "#{securityLogout.providerLogoutUrl}"
        )
)
public class OpenIdAuthenticationMechanismConfig {
}
