package com.sujay.CustomerSupportTicketSystem.controller;

import com.sujay.CustomerSupportTicketSystem.model.CreateTicketRequest;
import com.sujay.CustomerSupportTicketSystem.model.Ticket;
import com.sujay.CustomerSupportTicketSystem.model.UpdateTicketStatusRequest;
import com.sujay.CustomerSupportTicketSystem.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<Ticket> createTicket(@RequestBody CreateTicketRequest request){
        return ResponseEntity.ok(ticketService.createTicket(request));
    }

    @PatchMapping("{ticketId}/assign/{agentId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Ticket> assignTicket(@PathVariable Long ticketId,@PathVariable Long agentId) {
        return ResponseEntity.ok(ticketService.assignTicket(ticketId,agentId));
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<Ticket>> getTickets(){
        return ResponseEntity.ok(ticketService.getTickets());
    }

    @GetMapping("{ticketId}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Ticket> getTicketById(@PathVariable Long ticketId){
        return ResponseEntity.ok(ticketService.getTicketById(ticketId));
    }

    @PatchMapping("{ticketId}/status")
    @PreAuthorize("hasRole('AGENT') or hasRole('ADMIN')")
    public ResponseEntity<Ticket> updateStatus(@PathVariable Long ticketId,
                                               @RequestBody UpdateTicketStatusRequest request){
        return ResponseEntity.ok(ticketService.updateStatus(ticketId, request.getStatus()));
    }

}
