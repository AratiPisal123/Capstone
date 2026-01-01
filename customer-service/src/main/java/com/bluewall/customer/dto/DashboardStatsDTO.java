package com.bluewall.customer.dto;

/**
 * DTO to hold dashboard statistics for a user
 */
public class DashboardStatsDTO {

    private int ordersInTransit;
    private int activeSubscriptions;
    private int savedPrescriptions;
    private int wishlistItems;
    private int addressesCount;
    private int openTickets;

    // Default constructor
    public DashboardStatsDTO() {
    }

    // All-args constructor
    public DashboardStatsDTO(int ordersInTransit, int activeSubscriptions, int savedPrescriptions,
            int wishlistItems, int addressesCount, int openTickets) {
        this.ordersInTransit = ordersInTransit;
        this.activeSubscriptions = activeSubscriptions;
        this.savedPrescriptions = savedPrescriptions;
        this.wishlistItems = wishlistItems;
        this.addressesCount = addressesCount;
        this.openTickets = openTickets;
    }

    // Getters
    public int getOrdersInTransit() {
        return ordersInTransit;
    }

    public int getActiveSubscriptions() {
        return activeSubscriptions;
    }

    public int getSavedPrescriptions() {
        return savedPrescriptions;
    }

    public int getWishlistItems() {
        return wishlistItems;
    }

    public int getAddressesCount() {
        return addressesCount;
    }

    public int getOpenTickets() {
        return openTickets;
    }

    // Setters
    public void setOrdersInTransit(int ordersInTransit) {
        this.ordersInTransit = ordersInTransit;
    }

    public void setActiveSubscriptions(int activeSubscriptions) {
        this.activeSubscriptions = activeSubscriptions;
    }

    public void setSavedPrescriptions(int savedPrescriptions) {
        this.savedPrescriptions = savedPrescriptions;
    }

    public void setWishlistItems(int wishlistItems) {
        this.wishlistItems = wishlistItems;
    }

    public void setAddressesCount(int addressesCount) {
        this.addressesCount = addressesCount;
    }

    public void setOpenTickets(int openTickets) {
        this.openTickets = openTickets;
    }
}
