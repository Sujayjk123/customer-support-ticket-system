package com.sujay.CustomerSupportTicketSystem.service;

import com.sujay.CustomerSupportTicketSystem.model.Comment;
import com.sujay.CustomerSupportTicketSystem.model.CreateCommentRequest;
import com.sujay.CustomerSupportTicketSystem.model.Ticket;
import com.sujay.CustomerSupportTicketSystem.model.User;
import com.sujay.CustomerSupportTicketSystem.repository.CommentsRepository;
import com.sujay.CustomerSupportTicketSystem.repository.TicketRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentsService {

    @Autowired
    TicketRepository ticketRepository;

    @Autowired
    CurrentUserService currentUserService;

    @Autowired
    CommentsRepository commentsRepository;

    @Autowired
    TicketService ticketService;

    public Comment postComment(Long ticketId, CreateCommentRequest request) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(()-> new RuntimeException("Ticket not found : " + ticketId));

        User user =  currentUserService.getCurrentUser();

        ticketService.checkAccess(user,ticket);

        Comment comment = new Comment();

        comment.setAuthor(user);
        comment.setMessage(request.getMessage());
        comment.setTicket(ticket);


        if (user.getRole().equals(User.Role.CUSTOMER))
        {
            comment.setInternal(false);
        }else {
            comment.setInternal(request.isInternal());
        }
        return commentsRepository.save(comment);
    }

    public List<Comment> getComments(Long ticketId) {

        List<Comment> commentList = new ArrayList<>();
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(()-> new RuntimeException("Ticket not found with id: " + ticketId));

        User user = currentUserService.getCurrentUser();
        ticketService.checkAccess(user,ticket);

        commentList = commentsRepository.findByTicket(ticket);

        if(user.getRole().equals(User.Role.CUSTOMER)){
            return commentList.stream()
                    .filter(c -> !c.isInternal())
                    .collect(Collectors.toList());
        }
        return commentList;
    }
}
