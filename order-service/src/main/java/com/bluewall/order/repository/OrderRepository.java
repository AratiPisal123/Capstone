package com.bluewall.order.repository;

import com.bluewall.order.entity.Order;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class OrderRepository implements PanacheRepositoryBase<Order, String> {

    public List<Order> findByUserId(String userId) {
        return list("userId = ?1", Sort.descending("createdAt"), userId);
    }

    public Optional<Order> findByOrderNumber(String orderNumber) {
        return find("orderNumber", orderNumber).firstResultOptional();
    }

    public List<Order> findByUserIdAndStatus(String userId, Order.OrderStatus status) {
        return list("userId = ?1 AND status = ?2", Sort.descending("createdAt"), userId, status);
    }

    public long countByUserId(String userId) {
        return count("userId", userId);
    }
}
