package io.mahmoud.security.config;

import io.mahmoud.security.MatchesVaribleAuthorizationManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.http.HttpMethod;
import org.springframework.security.authorization.AuthorityAuthorizationManager;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.AuthorizationManagers;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.annotation.AnnotationTemplateExpressionDefaults;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableAspectJAutoProxy
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> {

                    auth.requestMatchers(HttpMethod.POST, "/users").permitAll();

                    auth.requestMatchers("/users/profile/{username}").access(
                            AuthorizationManagers.anyOf(
                                    new MatchesVaribleAuthorizationManager("username"),
                                    AuthorityAuthorizationManager.hasAnyRole("ADMIN", "MANAGER")
                            )
                    );

                    auth.requestMatchers("/users/google").access((authentication, context) -> {
                        boolean isGoogleEmail = authentication.get().getName() != null &&
                                authentication.get().getName().endsWith("@gmail.com");
                        return new AuthorizationDecision(isGoogleEmail);
                    });

                    auth.anyRequest().authenticated();
                })
                .httpBasic(Customizer.withDefaults())
                .build();
    }



    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }


    @Bean
    public AnnotationTemplateExpressionDefaults expressionDefaults(){return new AnnotationTemplateExpressionDefaults();}


}