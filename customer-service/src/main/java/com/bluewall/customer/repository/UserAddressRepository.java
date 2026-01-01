package com.bluewall.customer.repository;

import com.bluewall.customer.entity.UserAddress;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class UserAddressRepository implements PanacheRepositoryBase<UserAddress, String> {
    
    public List<UserAddress> findByUserId(String userId) {
        return list("userId", userId);
    }
    
    public UserAddress findDefaultByUserId(String userId) {
        return find("userId = ?1 AND isDefault = true", userId).firstResult();
    }
    
    @Transactional
    public void clearDefaultsForUser(String userId) {
        update("isDefault = false WHERE userId = ?1", userId);
    }
}