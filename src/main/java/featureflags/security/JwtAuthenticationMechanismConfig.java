package featureflags.security;

import jakarta.enterprise.context.ApplicationScoped;

import java.net.URI;

@ApplicationScoped
@JwtMechanism
public class JwtAuthenticationMechanismConfig extends JwtAuthenticationMechanism {

    public JwtAuthenticationMechanismConfig() {
        super(
                "http://localhost:8089",
                "feature-flag-manager",
                URI.create("http://localhost:8089/oauth2/jwks")
        );
    }

}
