package com.bluewall.customer.repository;

import com.bluewall.customer.entity.UserProfile;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class UserProfileRepository implements PanacheRepositoryBase<UserProfile, String> {
    
    public Optional<UserProfile> findByUserId(String userId) {
        return find("userId", userId).firstResultOptional();
    }
}