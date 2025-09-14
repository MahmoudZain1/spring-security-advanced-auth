package io.mahmoud.security.aspect;

import io.mahmoud.security.annotation.AllowedDomains;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
public class AllowedDomainsAspect {

    @Before("@annotation(allowedDomains)")
    public void checkDomain(AllowedDomains allowedDomains) {
        var auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            throw new AccessDeniedException("Access Denied: User is not authenticated");
        }

        String userName = auth.getName();
        String[] allowedDomains_array = allowedDomains.domains();
        boolean match = Arrays.stream(allowedDomains_array)
                .anyMatch(domain -> userName.endsWith("@" + domain));
        if (!match) {
            throw new AccessDeniedException("Access Denied: Email domain not allowed");
        }
    }




}
