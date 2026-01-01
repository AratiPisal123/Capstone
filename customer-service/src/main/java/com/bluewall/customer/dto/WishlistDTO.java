package com.bluewall.customer.dto;

import java.time.LocalDateTime;
import java.util.List;

public class WishlistDTO {

    private String wishlistId;
    private String userId;
    private String name;
    private LocalDateTime createdAt;
    private List<WishlistItemDTO> items;

    public WishlistDTO() {
    }

    public WishlistDTO(String wishlistId, String userId, String name,
            LocalDateTime createdAt, List<WishlistItemDTO> items) {
        this.wishlistId = wishlistId;
        this.userId = userId;
        this.name = name;
        this.createdAt = createdAt;
        this.items = items;
    }

    // Getters
    public String getWishlistId() {
        return wishlistId;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<WishlistItemDTO> getItems() {
        return items;
    }

    // Setters
    public void setWishlistId(String wishlistId) {
        this.wishlistId = wishlistId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setItems(List<WishlistItemDTO> items) {
        this.items = items;
    }
}
