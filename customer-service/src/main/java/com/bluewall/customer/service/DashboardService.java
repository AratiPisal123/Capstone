package com.bluewall.customer.service;

import com.bluewall.customer.dto.DashboardStatsDTO;
import com.bluewall.customer.repository.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DashboardService {

    @Inject
    UserAddressRepository addressRepository;

    @Inject
    WishlistRepository wishlistRepository;

    @Inject
    SupportTicketRepository ticketRepository;

    public DashboardStatsDTO getDashboardStats(String userId) {
        // Count addresses
        int addressCount = addressRepository.findByUserId(userId).size();

        // Count wishlist items
        int wishlistCount = wishlistRepository.findByUserId(userId).stream()
                .mapToInt(w -> w.getItems().size())
                .sum();

        // Count open tickets
        long openTickets = ticketRepository.count(
                "userId = ?1 AND status IN ('OPEN', 'PENDING_USER', 'PENDING_INTERNAL')",
                userId
        );

        // Create DTO manually
        DashboardStatsDTO dto = new DashboardStatsDTO();
        dto.setOrdersInTransit(0); // Will be fetched from Order Service
        dto.setActiveSubscriptions(0); // Will be fetched from Order Service
        dto.setSavedPrescriptions(0); // Will be fetched from Order Service
        dto.setWishlistItems(wishlistCount);
        dto.setAddressesCount(addressCount);
        dto.setOpenTickets((int) openTickets);

        return dto;
    }
}
