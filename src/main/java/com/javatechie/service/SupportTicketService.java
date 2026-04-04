package com.javatechie.service;

import com.javatechie.entity.Priority;
import com.javatechie.entity.SupportTicket;
import com.javatechie.entity.TicketStatus;
import com.javatechie.repository.SupportTicketRepository;
import com.javatechie.util.TicketHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SupportTicketService {

    private final SupportTicketRepository supportTicketRepository;

    public SupportTicket createSupportTicket(String description, String customerEmail) {
        SupportTicket supportTicket = new SupportTicket();
        supportTicket.setTitle(TicketHelper.generateTitle(description));
        supportTicket.setDescription(description);
        supportTicket.setCustomerEmail(customerEmail);
        supportTicket.setPriority(TicketHelper.detectPriority(description));
        supportTicket.setCategory(TicketHelper.detectCategory(description));
        supportTicket.setStatus(TicketStatus.OPEN);
        supportTicket.setAssignedTo(TicketHelper.assignEngineer(supportTicket.getCategory()));
        supportTicket.setCreatedAt(LocalDateTime.now());
        supportTicket.setUpdatedAt(LocalDateTime.now());
        supportTicket.setSlaDeadline(TicketHelper.calculateSLA(supportTicket.getPriority()));
        return supportTicketRepository.save(supportTicket);
    }

    public SupportTicket getTicketDetail(Long ticketId) {
        return supportTicketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + ticketId));
    }

    public String addComment(Long id, String comment) {
        SupportTicket ticket = getTicketDetail(id);
        ticket.getComments().add(comment);
        ticket.setUpdatedAt(LocalDateTime.now());
        supportTicketRepository.save(ticket);

        return "Ticket " + id + " has been added to HIGH priority";
    }

    public String escalateTicket(Long id) {
        SupportTicket ticket = getTicketDetail(id);
        ticket.setIsEscalated(true);
        ticket.setPriority(Priority.HIGH);
        ticket.setUpdatedAt(LocalDateTime.now());
        supportTicketRepository.save(ticket);

        return "Ticket " + id + " has been escalated to HIGH priority";
    }

    // Get a list of all support ticket
    public List<SupportTicket> getAllTickets() {
        return supportTicketRepository.findAll();
    }
}
