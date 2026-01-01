package com.bluewall.order.repository;

import com.bluewall.order.entity.CartItem;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class CartItemRepository implements PanacheRepositoryBase<CartItem, String> {

    public List<CartItem> findByCartId(String cartId) {
        return list("cart.cartId = ?1", cartId);
    }

    public Optional<CartItem> findByCartAndProduct(String cartId, String productId) {
        return find("cart.cartId = ?1 and productId = ?2", cartId, productId).firstResultOptional();
    }

    public void deleteByCartId(String cartId) {
        delete("cart.cartId = ?1", cartId);
    }
}
