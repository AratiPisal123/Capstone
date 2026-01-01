// File: src/main/java/com/bluewall/order/dto/OrderSummaryDTO.java
package com.bluewall.order.dto;

import java.math.BigDecimal;

public class OrderSummaryDTO {

    private Integer totalOrders;
    private Integer ordersInTransit;
    private Integer ordersDelivered;
    private Integer ordersCancelled;
    private BigDecimal totalSpent;
    private Integer activeSubscriptions;
    private Integer savedPrescriptions;

    // No-arg constructor
    public OrderSummaryDTO() {
    }

    // All-args constructor
    public OrderSummaryDTO(Integer totalOrders, Integer ordersInTransit, Integer ordersDelivered,
            Integer ordersCancelled, BigDecimal totalSpent,
            Integer activeSubscriptions, Integer savedPrescriptions) {
        this.totalOrders = totalOrders;
        this.ordersInTransit = ordersInTransit;
        this.ordersDelivered = ordersDelivered;
        this.ordersCancelled = ordersCancelled;
        this.totalSpent = totalSpent;
        this.activeSubscriptions = activeSubscriptions;
        this.savedPrescriptions = savedPrescriptions;
    }

    // Getters and Setters
    public Integer getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(Integer totalOrders) {
        this.totalOrders = totalOrders;
    }

    public Integer getOrdersInTransit() {
        return ordersInTransit;
    }

    public void setOrdersInTransit(Integer ordersInTransit) {
        this.ordersInTransit = ordersInTransit;
    }

    public Integer getOrdersDelivered() {
        return ordersDelivered;
    }

    public void setOrdersDelivered(Integer ordersDelivered) {
        this.ordersDelivered = ordersDelivered;
    }

    public Integer getOrdersCancelled() {
        return ordersCancelled;
    }

    public void setOrdersCancelled(Integer ordersCancelled) {
        this.ordersCancelled = ordersCancelled;
    }

    public BigDecimal getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(BigDecimal totalSpent) {
        this.totalSpent = totalSpent;
    }

    public Integer getActiveSubscriptions() {
        return activeSubscriptions;
    }

    public void setActiveSubscriptions(Integer activeSubscriptions) {
        this.activeSubscriptions = activeSubscriptions;
    }

    public Integer getSavedPrescriptions() {
        return savedPrescriptions;
    }

    public void setSavedPrescriptions(Integer savedPrescriptions) {
        this.savedPrescriptions = savedPrescriptions;
    }
}
