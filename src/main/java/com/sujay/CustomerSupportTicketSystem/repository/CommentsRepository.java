package com.sujay.CustomerSupportTicketSystem.repository;

import com.sujay.CustomerSupportTicketSystem.model.Comment;
import com.sujay.CustomerSupportTicketSystem.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentsRepository extends JpaRepository<Comment,Long> {
    List<Comment> findByTicket(Ticket ticket);
}
