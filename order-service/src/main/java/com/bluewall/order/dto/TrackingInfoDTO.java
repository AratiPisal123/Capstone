package com.bluewall.order.dto;

import java.time.LocalDateTime;
import java.util.List;

public class TrackingInfoDTO {

    private String orderId;
    private String orderNumber;
    private String currentStatus;
    private String trackingNumber;
    private String carrierName;
    private LocalDateTime expectedDelivery;
    private List<StatusUpdate> statusHistory;

    // Getters and Setters
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getCarrierName() {
        return carrierName;
    }

    public void setCarrierName(String carrierName) {
        this.carrierName = carrierName;
    }

    public LocalDateTime getExpectedDelivery() {
        return expectedDelivery;
    }

    public void setExpectedDelivery(LocalDateTime expectedDelivery) {
        this.expectedDelivery = expectedDelivery;
    }

    public List<StatusUpdate> getStatusHistory() {
        return statusHistory;
    }

    public void setStatusHistory(List<StatusUpdate> statusHistory) {
        this.statusHistory = statusHistory;
    }

    // Inner class
    public static class StatusUpdate {

        private String status;
        private String description;
        private LocalDateTime timestamp;
        private String location;

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public LocalDateTime getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
        }

        public String getLocation() {
            return location;
        }

        public void setLocation(String location) {
            this.location = location;
        }
    }
}
