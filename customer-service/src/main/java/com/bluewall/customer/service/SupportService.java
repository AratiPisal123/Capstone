package com.bluewall.customer.service;

import java.util.List;
import java.util.stream.Collectors;

import com.bluewall.customer.dto.SupportTicketDTO;
import com.bluewall.customer.entity.SupportTicket;
import com.bluewall.customer.exception.BusinessException;
import com.bluewall.customer.repository.SupportTicketRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class SupportService {

    @Inject
    SupportTicketRepository ticketRepository;

    public List<SupportTicketDTO> getUserTickets(String userId) {
        return ticketRepository.findByUserId(userId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public SupportTicketDTO createTicket(String userId, SupportTicketDTO dto) {
        SupportTicket ticket = new SupportTicket();
        ticket.setUserId(userId);
        ticket.setSubject(dto.getSubject());
        ticket.setDescription(dto.getDescription());
        ticket.setCategory(dto.getCategory() != null
                ? SupportTicket.TicketCategory.valueOf(dto.getCategory().toUpperCase())
                : SupportTicket.TicketCategory.ORDER);
        ticket.setPriority(dto.getPriority() != null
                ? SupportTicket.TicketPriority.valueOf(dto.getPriority().toUpperCase())
                : SupportTicket.TicketPriority.MEDIUM);

        ticketRepository.persist(ticket);
        return toDTO(ticket);
    }

    public SupportTicketDTO getTicket(String userId, String ticketId) {
        SupportTicket ticket = ticketRepository.findByIdOptional(ticketId)
                .orElseThrow(() -> new BusinessException("Ticket not found"));

        if (!ticket.getUserId().equals(userId)) {
            throw new BusinessException("Unauthorized access");
        }

        return toDTO(ticket);
    }

    private SupportTicketDTO toDTO(SupportTicket ticket) {
        SupportTicketDTO dto = new SupportTicketDTO();
        dto.setTicketId(ticket.getTicketId());
        dto.setSubject(ticket.getSubject());
        dto.setDescription(ticket.getDescription());
        dto.setCategory(ticket.getCategory().name());
        dto.setStatus(ticket.getStatus().name());
        dto.setPriority(ticket.getPriority().name());
        dto.setCreatedAt(ticket.getCreatedAt());
        dto.setUpdatedAt(ticket.getUpdatedAt());
        return dto;
    }
}
