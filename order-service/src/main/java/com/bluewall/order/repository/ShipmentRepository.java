// File: src/main/java/com/bluewall/order/repository/ShipmentRepository.java
package com.bluewall.order.repository;

import java.util.List;
import java.util.Optional;

import com.bluewall.order.entity.Shipment;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ShipmentRepository implements PanacheRepositoryBase<Shipment, String> {

    public List<Shipment> findByOrderId(String orderId) {
        return list("orderId = ?1", orderId);
    }

    public Optional<Shipment> findByTrackingNumber(String trackingNumber) {
        return find("trackingNumber = ?1", trackingNumber).firstResultOptional();
    }
}
