package ma.elhassani.omayma.assurance.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuration de sécurité temporaire (permet tout) - sera remplacée en Partie C.6
 * par la vraie configuration Spring Security + JWT.
 */
@Configuration
public class TemporarySecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            .and()
            .headers().frameOptions().disable() // pour console H2
            .and()
            .authorizeRequests()
            .anyRequest().permitAll();
        return http.build();
    }
}
