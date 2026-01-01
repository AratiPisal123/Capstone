package com.bluewall.customer.repository;

import com.bluewall.customer.entity.User;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class UserRepository implements PanacheRepositoryBase<User, String> {
    
    public Optional<User> findByEmail(String email) {
        return find("email", email).firstResultOptional();
    }
    
    public Optional<User> findByPhone(String phone) {
        return find("phone", phone).firstResultOptional();
    }
    
    public Optional<User> findByEmailOrPhone(String identifier) {
        return find("email = ?1 OR phone = ?1", identifier).firstResultOptional();
    }
    
    public boolean existsByEmail(String email) {
        return count("email", email) > 0;
    }
    
    public boolean existsByPhone(String phone) {
        return count("phone", phone) > 0;
    }
}