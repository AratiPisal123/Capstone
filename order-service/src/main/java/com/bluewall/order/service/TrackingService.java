package com.bluewall.order.service;

import com.bluewall.order.dto.TrackingInfoDTO;
import com.bluewall.order.entity.Order;
import com.bluewall.order.entity.Shipment;
import com.bluewall.order.repository.OrderRepository;
import com.bluewall.order.repository.ShipmentRepository;
import com.bluewall.order.exception.BusinessException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class TrackingService {

    @Inject
    OrderRepository orderRepository;

    @Inject
    ShipmentRepository shipmentRepository;

    public TrackingInfoDTO getTrackingInfo(String orderId) {
        Order order = orderRepository.findByIdOptional(orderId)
                .orElseThrow(() -> new BusinessException("Order not found"));

        List<Shipment> shipments = shipmentRepository.findByOrderId(orderId);

        List<TrackingInfoDTO.StatusUpdate> statusHistory = new ArrayList<>();
        TrackingInfoDTO.StatusUpdate placed = new TrackingInfoDTO.StatusUpdate();
        placed.setStatus("PENDING");
        placed.setDescription("Order placed");
        placed.setTimestamp(order.getCreatedAt());
        statusHistory.add(placed);

        if (!shipments.isEmpty()) {
            Shipment shipment = shipments.get(0);
            TrackingInfoDTO.StatusUpdate shipped = new TrackingInfoDTO.StatusUpdate();
            shipped.setStatus("SHIPPED");
            shipped.setDescription("Order shipped");
            shipped.setTimestamp(shipment.getShippedAt());
            statusHistory.add(shipped);
        }

        TrackingInfoDTO dto = new TrackingInfoDTO();
        dto.setOrderId(order.getOrderId());
        dto.setOrderNumber(order.getOrderNumber());
        dto.setCurrentStatus(order.getStatus().name());
        dto.setTrackingNumber(shipments.isEmpty() ? null : shipments.get(0).getTrackingNumber());
        dto.setCarrierName(shipments.isEmpty() ? null : shipments.get(0).getCarrierName());
        dto.setStatusHistory(statusHistory);

        return dto;
    }
}
