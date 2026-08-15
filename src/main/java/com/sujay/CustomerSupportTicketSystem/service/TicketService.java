package com.sujay.CustomerSupportTicketSystem.service;

import com.sujay.CustomerSupportTicketSystem.model.CreateTicketRequest;
import com.sujay.CustomerSupportTicketSystem.model.Ticket;
import com.sujay.CustomerSupportTicketSystem.model.User;
import com.sujay.CustomerSupportTicketSystem.repository.TicketRepository;
import com.sujay.CustomerSupportTicketSystem.repository.UserRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CurrentUserService currentUserService;
    public Ticket createTicket(CreateTicketRequest request) {

        User customer = currentUserService.getCurrentUser();
        Ticket ticket = new Ticket();
        ticket.setDescription(request.getDescription());
        ticket.setTitle(request.getTitle());
        ticket.setPriority(Ticket.TicketPriority.valueOf(request.getPriority()));
        ticket.setCreatedBy(customer);
        ticket.setStatus(Ticket.TicketStatus.OPEN);
        return (Ticket) ticketRepository.save(ticket);
    }

    public Ticket assignTicket(Long ticketId, Long agentId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found of ID: "+ticketId));

        User agent = userRepository.findById(agentId)
                .orElseThrow(()-> new RuntimeException("Agent with ID" + agentId + "not found"));

        if(agent.getRole() != User.Role.AGENT)
            throw new RuntimeException("Agent with ID: " + agentId + "not an agent");

        ticket.setAssignedTo(agent);
        ticket.setStatus(Ticket.TicketStatus.IN_PROGRESS);

        return ticketRepository.save(ticket);

    }
}
