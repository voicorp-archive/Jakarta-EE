package featureflags.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.sql.DataSource;

@Configuration
public class UserConfig {

    static final String USERS_BY_USERNAME_QUERY =
            "select login, password, true from users where login = ? and password is not null";

    static final String AUTHORITIES_BY_USERNAME_QUERY =
            "select login, 'ROLE_' || role from users where login = ?";

    @Bean
    public UserDetailsService users(DataSource dataSource) {
        JdbcDaoImpl users = new JdbcDaoImpl();
        users.setDataSource(dataSource);
        users.setUsersByUsernameQuery(USERS_BY_USERNAME_QUERY);
        users.setAuthoritiesByUsernameQuery(AUTHORITIES_BY_USERNAME_QUERY);
        return users;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        DelegatingPasswordEncoder encoder =
                (DelegatingPasswordEncoder) PasswordEncoderFactories.createDelegatingPasswordEncoder();
        encoder.setDefaultPasswordEncoderForMatches(new JakartaPbkdf2PasswordEncoder());
        return encoder;
    }

}
