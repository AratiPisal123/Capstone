package com.bluewall.customer.repository;

import com.bluewall.customer.entity.SupportTicket;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class SupportTicketRepository implements PanacheRepositoryBase<SupportTicket, String> {
    
    public List<SupportTicket> findByUserId(String userId) {
        return list("userId = ?1 ORDER BY createdAt DESC", userId);
    }
    
    public List<SupportTicket> findByUserIdAndStatus(String userId, String status) {
        return list("userId = ?1 AND status = ?2 ORDER BY createdAt DESC", 
                   userId, status);
    }
}