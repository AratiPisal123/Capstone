// File: src/main/java/com/bluewall/order/repository/ReturnRepository.java
package com.bluewall.order.repository;

import com.bluewall.order.entity.Return;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ReturnRepository implements PanacheRepositoryBase<Return, String> {

    public List<Return> findByUserId(String userId) {
        return list("userId = ?1", userId);
    }

    public Optional<Return> findByOrderId(String orderId) {
        return find("orderId = ?1", orderId).firstResultOptional();
    }

    public List<Return> findByStatus(Return.ReturnStatus status) {
        return list("status = ?1", status);
    }
}
