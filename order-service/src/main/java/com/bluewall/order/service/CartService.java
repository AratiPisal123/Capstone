package com.bluewall.order.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.bluewall.order.dto.AddToCartRequest;
import com.bluewall.order.dto.CartDTO;
import com.bluewall.order.dto.CartItemDTO;
import com.bluewall.order.entity.Cart;
import com.bluewall.order.entity.CartItem;
import com.bluewall.order.entity.Product;
import com.bluewall.order.exception.BusinessException;
import com.bluewall.order.repository.CartItemRepository;
import com.bluewall.order.repository.CartRepository;
import com.bluewall.order.repository.ProductRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CartService {

    @Inject
    CartRepository cartRepository;

    @Inject
    CartItemRepository cartItemRepository;

    @Inject
    ProductRepository productRepository;

    public CartDTO getCartByUserId(String userId) {
        Cart cart = cartRepository.findActiveByUserId(userId)
                .orElseGet(() -> createNewCart(userId));
        return toDTO(cart);
    }

    @Transactional
    public CartDTO addToCart(String userId, AddToCartRequest request) {
        Cart cart = cartRepository.findActiveByUserId(userId)
                .orElseGet(() -> createNewCart(userId));

        Product product = productRepository.findByIdOptional(request.getProductId())
                .orElseThrow(() -> new BusinessException("Product not found"));

        CartItem existingItem = cartItemRepository.findByCartAndProduct(cart.getCartId(), request.getProductId())
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + request.getQuantity());
            cartItemRepository.persist(existingItem);
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProductId(request.getProductId());
            newItem.setQuantity(request.getQuantity());
            newItem.setUnitPriceSnapshot(getProductPrice(product));
            cartItemRepository.persist(newItem);
        }

        return toDTO(cart);
    }

    @Transactional
    public CartDTO updateCartItem(String userId, String itemId, int quantity) {
        CartItem item = cartItemRepository.findByIdOptional(itemId)
                .orElseThrow(() -> new BusinessException("Cart item not found"));

        if (!item.getCart().getUserId().equals(userId)) {
            throw new BusinessException("Unauthorized access");
        }

        item.setQuantity(quantity);
        cartItemRepository.persist(item);

        return toDTO(item.getCart());
    }

    @Transactional
    public void removeFromCart(String userId, String itemId) {
        CartItem item = cartItemRepository.findByIdOptional(itemId)
                .orElseThrow(() -> new BusinessException("Cart item not found"));

        if (!item.getCart().getUserId().equals(userId)) {
            throw new BusinessException("Unauthorized access");
        }

        cartItemRepository.delete(item);
    }

    @Transactional
    public void clearCart(String userId) {
        Cart cart = cartRepository.findActiveByUserId(userId)
                .orElseThrow(() -> new BusinessException("Cart not found"));
        cartItemRepository.deleteByCartId(cart.getCartId());
    }

    @Transactional
    public Cart createNewCart(String userId) {
        Cart cart = new Cart();
        cart.setUserId(userId);
        cart.setStatus(Cart.CartStatus.ACTIVE);
        cartRepository.persist(cart);
        return cart;
    }

    private CartDTO toDTO(Cart cart) {
        List<CartItem> items = cartItemRepository.findByCartId(cart.getCartId());
        List<CartItemDTO> itemDTOs = new ArrayList<>();

        for (CartItem item : items) {
            itemDTOs.add(toItemDTO(item));
        }

        BigDecimal totalAmount = BigDecimal.ZERO;
        for (CartItem item : items) {
            totalAmount = totalAmount.add(item.getUnitPriceSnapshot()
                    .multiply(BigDecimal.valueOf(item.getQuantity())));
        }

        CartDTO dto = new CartDTO();
        dto.setCartId(cart.getCartId());
        dto.setUserId(cart.getUserId());
        dto.setItems(itemDTOs);
        dto.setTotalAmount(totalAmount);
        dto.setItemCount(items.size());
        return dto;
    }

    private CartItemDTO toItemDTO(CartItem item) {
        Product product = productRepository.findByIdOptional(item.getProductId()).orElse(null);

        CartItemDTO dto = new CartItemDTO();
        dto.setCartItemId(item.getCartItemId());
        dto.setProductId(item.getProductId());
        dto.setProductName(product != null ? product.getName() : "Unknown Product");
        dto.setQuantity(item.getQuantity());
        dto.setUnitPrice(item.getUnitPriceSnapshot());
        dto.setTotalPrice(item.getUnitPriceSnapshot().multiply(BigDecimal.valueOf(item.getQuantity())));
        dto.setPrescriptionRequired(product != null && product.getPrescriptionRequired());
        dto.setProductImage(product != null ? product.getImageUrl() : null);
        return dto;
    }

    private BigDecimal getProductPrice(Product product) {
        return product.getPrice() != null ? product.getPrice() : BigDecimal.ZERO;
    }
}
