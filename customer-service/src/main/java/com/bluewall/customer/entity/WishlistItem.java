package com.bluewall.customer.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "wishlist_items")
public class WishlistItem extends PanacheEntityBase {

    @Id
    @Column(name = "wishlist_item_id", length = 36)
    private String wishlistItemId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wishlist_id", nullable = false)
    private Wishlist wishlist;

    @Column(name = "product_id", nullable = false, length = 36)
    private String productId;

    @Column(name = "added_at")
    private LocalDateTime addedAt;

    // Default constructor
    public WishlistItem() {
    }

    // All-args constructor
    public WishlistItem(String wishlistItemId, Wishlist wishlist, String productId, LocalDateTime addedAt) {
        this.wishlistItemId = wishlistItemId;
        this.wishlist = wishlist;
        this.productId = productId;
        this.addedAt = addedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (wishlistItemId == null) {
            wishlistItemId = java.util.UUID.randomUUID().toString();
        }
        addedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public String getWishlistItemId() {
        return wishlistItemId;
    }

    public void setWishlistItemId(String wishlistItemId) {
        this.wishlistItemId = wishlistItemId;
    }

    public Wishlist getWishlist() {
        return wishlist;
    }

    public void setWishlist(Wishlist wishlist) {
        this.wishlist = wishlist;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public LocalDateTime getAddedAt() {
        return addedAt;
    }

    public void setAddedAt(LocalDateTime addedAt) {
        this.addedAt = addedAt;
    }
}
