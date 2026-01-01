package com.bluewall.order.repository;

import com.bluewall.order.entity.OrderItem;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class OrderItemRepository implements PanacheRepositoryBase<OrderItem, String> {

    public List<OrderItem> findByOrderId(String orderId) {
        return find("order.orderId = ?1", orderId).list(); // returns List<OrderItem>
    }
}
