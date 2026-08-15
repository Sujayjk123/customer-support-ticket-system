package com.sujay.CustomerSupportTicketSystem.repository;

import com.sujay.CustomerSupportTicketSystem.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketRepository extends JpaRepository<Ticket,Long> {
}
