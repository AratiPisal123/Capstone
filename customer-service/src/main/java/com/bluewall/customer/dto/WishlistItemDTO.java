package com.bluewall.customer.dto;

import java.time.LocalDateTime;

public class WishlistItemDTO {

    private String wishlistItemId;
    private String productId;
    private LocalDateTime addedAt;

    public WishlistItemDTO() {
    }

    public WishlistItemDTO(String wishlistItemId, String productId, LocalDateTime addedAt) {
        this.wishlistItemId = wishlistItemId;
        this.productId = productId;
        this.addedAt = addedAt;
    }

    // Getters
    public String getWishlistItemId() {
        return wishlistItemId;
    }

    public String getProductId() {
        return productId;
    }

    public LocalDateTime getAddedAt() {
        return addedAt;
    }

    // Setters
    public void setWishlistItemId(String wishlistItemId) {
        this.wishlistItemId = wishlistItemId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public void setAddedAt(LocalDateTime addedAt) {
        this.addedAt = addedAt;
    }
}
