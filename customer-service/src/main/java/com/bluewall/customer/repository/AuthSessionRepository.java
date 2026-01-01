package com.bluewall.customer.repository;

import com.bluewall.customer.entity.AuthSession;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
public class AuthSessionRepository implements PanacheRepositoryBase<AuthSession, String> {
    
    public List<AuthSession> findActiveByUserId(String userId) {
        return list("userId = ?1 AND expiresAt > ?2 AND revokedAt IS NULL", 
                   userId, LocalDateTime.now());
    }
    
    public void revokeSession(String sessionId) {
        update("revokedAt = ?1 WHERE sessionId = ?2", 
               LocalDateTime.now(), sessionId);
    }
}