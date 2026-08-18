package com.sujay.CustomerSupportTicketSystem.service;

import com.sujay.CustomerSupportTicketSystem.model.CreateTicketRequest;
import com.sujay.CustomerSupportTicketSystem.model.Ticket;
import com.sujay.CustomerSupportTicketSystem.model.UpdateTicketStatusRequest;
import com.sujay.CustomerSupportTicketSystem.model.User;
import com.sujay.CustomerSupportTicketSystem.repository.TicketRepository;
import com.sujay.CustomerSupportTicketSystem.repository.UserRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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

    public List<Ticket> getTickets() {

        User currentUser = currentUserService.getCurrentUser();
        switch (currentUser.getRole()){

            case ADMIN -> {
                return ticketRepository.findAll();
            }
            case AGENT -> {
                return ticketRepository.findByAssignedTo(currentUser);
            }
            case CUSTOMER -> {
                return ticketRepository.findByCreatedBy(currentUser);
            }
            default -> throw new RuntimeException("Unknown Role");
        }
    }

    public Ticket getTicketById(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(()->new RuntimeException("Ticket not Found"));
        User user = currentUserService.getCurrentUser();
        checkAccess(user,ticket);
        return ticket;
    }

    public void checkAccess(User user,Ticket ticket){
        boolean isOwner = ticket.getCreatedBy().getUserId() .equals(user.getUserId());
        boolean isAssignedAgent = ticket.getAssignedTo() != null
                && ticket.getAssignedTo().getUserId().equals(user.getUserId());

        boolean isAdmin = user.getRole().equals(User.Role.ADMIN);

        if(!isAdmin && !isAssignedAgent && !isOwner){
            throw new RuntimeException("You do not have permission to access this ticket");
        }
    }

    public Ticket updateStatus(Long ticketId, String request) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(()-> new RuntimeException("Ticket not found with id: " + ticketId));
        User user = currentUserService.getCurrentUser();
        checkAccess(user,ticket);
        ticket.setStatus(Ticket.TicketStatus.valueOf(request));
        return ticketRepository.save(ticket);
    }
}
