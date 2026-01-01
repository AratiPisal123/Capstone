package com.bluewall.order.repository;

import com.bluewall.order.entity.Cart;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class CartRepository implements PanacheRepositoryBase<Cart, String> {

    public Optional<Cart> findActiveByUserId(String userId) {
        return find("userId = ?1 AND status = ?2", userId, Cart.CartStatus.ACTIVE)
                .firstResultOptional();
    }

    public Optional<Cart> findBySessionId(String sessionId) {
        return find("sessionId = ?1 AND status = ?2", sessionId, Cart.CartStatus.ACTIVE)
                .firstResultOptional();
    }
}
