package com.sujay.CustomerSupportTicketSystem.repository;

import com.sujay.CustomerSupportTicketSystem.model.Ticket;
import com.sujay.CustomerSupportTicketSystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket,Long> {
    List<Ticket> findByAssignedTo(User currentUser);

    List<Ticket> findByCreatedBy(User currentUser);
}
