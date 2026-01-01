package com.bluewall.customer.repository;

import com.bluewall.customer.entity.WishlistItem;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class WishlistItemRepository implements PanacheRepositoryBase<WishlistItem, String> {
    
    public List<WishlistItem> findByWishlistId(String wishlistId) {
        return list("wishlist.wishlistId", wishlistId);
    }
    
    public Optional<WishlistItem> findByWishlistAndProduct(String wishlistId, String productId) {
        return find("wishlist.wishlistId = ?1 AND productId = ?2", 
                   wishlistId, productId).firstResultOptional();
    }
    
    public boolean existsInWishlist(String wishlistId, String productId) {
        return count("wishlist.wishlistId = ?1 AND productId = ?2", 
                    wishlistId, productId) > 0;
    }
    
    public void deleteByWishlistIdAndProductId(String wishlistId, String productId) {
        delete("wishlist.wishlistId = ?1 AND productId = ?2", wishlistId, productId);
    }
}