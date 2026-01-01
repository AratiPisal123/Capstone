// File: src/main/java/com/bluewall/order/service/ShipmentService.java
package com.bluewall.order.service;

import java.util.List;
import java.util.stream.Collectors;

import com.bluewall.order.dto.ShipmentDTO;
import com.bluewall.order.entity.Shipment;
import com.bluewall.order.exception.BusinessException;
import com.bluewall.order.repository.ShipmentRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ShipmentService {

    @Inject
    ShipmentRepository shipmentRepository;

    public List<ShipmentDTO> getOrderShipments(String orderId) {
        return shipmentRepository.findByOrderId(orderId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ShipmentDTO getShipmentByTracking(String trackingNumber) {
        Shipment shipment = shipmentRepository.findByTrackingNumber(trackingNumber)
                .orElseThrow(() -> new BusinessException("Shipment not found"));
        return toDTO(shipment);
    }

    @Transactional
    public ShipmentDTO createShipment(String orderId, String warehouseId, String carrierName) {
        Shipment shipment = new Shipment();
        shipment.setOrderId(orderId);
        shipment.setWarehouseId(warehouseId);
        shipment.setCarrierName(carrierName);
        shipment.setStatus(Shipment.ShipmentStatus.PENDING);

        shipmentRepository.persist(shipment);
        return toDTO(shipment);
    }

    private ShipmentDTO toDTO(Shipment shipment) {
        ShipmentDTO dto = new ShipmentDTO();
        dto.setShipmentId(shipment.getShipmentId());
        dto.setOrderId(shipment.getOrderId());
        dto.setWarehouseId(shipment.getWarehouseId());
        dto.setCarrierName(shipment.getCarrierName());
        dto.setTrackingNumber(shipment.getTrackingNumber());
        dto.setStatus(shipment.getStatus().name());
        dto.setShippedAt(shipment.getShippedAt());
        dto.setDeliveredAt(shipment.getDeliveredAt());
        dto.setCreatedAt(shipment.getCreatedAt());
        return dto;
    }
}
