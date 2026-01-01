package com.bluewall.customer.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "wishlists")
public class Wishlist extends PanacheEntityBase {

    @Id
    @Column(name = "wishlist_id", length = 36)
    private String wishlistId;

    @Column(name = "user_id", nullable = false, length = 36)
    private String userId;

    private String name;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "wishlist", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<WishlistItem> items = new ArrayList<>();

    // Default constructor
    public Wishlist() {
    }

    // All-args constructor
    public Wishlist(String wishlistId, String userId, String name, LocalDateTime createdAt, List<WishlistItem> items) {
        this.wishlistId = wishlistId;
        this.userId = userId;
        this.name = name;
        this.createdAt = createdAt;
        this.items = items;
    }

    @PrePersist
    protected void onCreate() {
        if (wishlistId == null) {
            wishlistId = java.util.UUID.randomUUID().toString();
        }
        createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public String getWishlistId() {
        return wishlistId;
    }

    public void setWishlistId(String wishlistId) {
        this.wishlistId = wishlistId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<WishlistItem> getItems() {
        return items;
    }

    public void setItems(List<WishlistItem> items) {
        this.items = items;
    }
}
