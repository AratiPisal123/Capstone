package com.bluewall.customer.util;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.time.Instant;

@ApplicationScoped
public class JwtUtil {

    @ConfigProperty(name = "app.jwt.secret")
    String secret;

    @ConfigProperty(name = "app.jwt.expiration")
    Long expiration;

    @ConfigProperty(name = "mp.jwt.verify.issuer")
    String issuer;

    public String generateToken(String userId, String email) {
        long expirationTime = Instant.now().plusSeconds(expiration / 1000).getEpochSecond();

        return Jwt.issuer(issuer)
                .subject(userId)
                .claim("email", email)
                .claim("userId", userId)
                .expiresAt(expirationTime)
                .sign();
    }
}
