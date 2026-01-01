package com.bluewall.customer.repository;

import com.bluewall.customer.entity.Wishlist;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class WishlistRepository implements PanacheRepositoryBase<Wishlist, String> {
    
    public List<Wishlist> findByUserId(String userId) {
        return list("userId", userId);
    }
    
    public Optional<Wishlist> findDefaultWishlist(String userId) {
        return find("userId = ?1 ORDER BY createdAt ASC", userId)
                .firstResultOptional();
    }
}