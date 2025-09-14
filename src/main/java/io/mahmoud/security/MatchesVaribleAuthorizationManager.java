package io.mahmoud.security;

import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;

import java.util.function.Supplier;

public class MatchesVaribleAuthorizationManager implements AuthorizationManager<RequestAuthorizationContext> {

    private final String username;

    public MatchesVaribleAuthorizationManager(String username) {
        this.username = username;
    }

    @Override
    public AuthorizationDecision check(Supplier<Authentication> authentication, RequestAuthorizationContext object) {

        Authentication authenticationSupplier = authentication.get();
        String pathVariable =  object.getVariables().get(this.username);
        String authenticationName = authenticationSupplier.getName();
        boolean isMatch = pathVariable != null && pathVariable.equals(authenticationName);
        return new AuthorizationDecision(isMatch);
    }


}
