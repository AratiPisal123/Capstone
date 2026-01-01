// File: src/main/java/com/bluewall/order/dto/UpdateCartItemRequest.java
package com.bluewall.order.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class UpdateCartItemRequest {

    @NotBlank(message = "Cart item ID is required")
    private String cartItemId;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;

    public UpdateCartItemRequest() {
    }

    public String getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(String cartItemId) {
        this.cartItemId = cartItemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
