package com.bluewall.customer.config;

import java.util.Optional;

import io.quarkus.security.identity.SecurityIdentity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class SecurityConfig {

    private final SecurityIdentity securityIdentity;

    @Inject
    public SecurityConfig(SecurityIdentity securityIdentity) {
        this.securityIdentity = securityIdentity;
    }

    public Optional<String> getCurrentUserId() {
        if (securityIdentity.isAnonymous()) {
            return Optional.empty();
        }
        return Optional.of(securityIdentity.getPrincipal().getName());
    }

    public boolean isAuthenticated() {
        return !securityIdentity.isAnonymous();
    }
}
