package com.sujay.CustomerSupportTicketSystem.controller;

import com.sujay.CustomerSupportTicketSystem.model.Comment;
import com.sujay.CustomerSupportTicketSystem.model.CreateCommentRequest;
import com.sujay.CustomerSupportTicketSystem.service.CommentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CommentsController {

    @Autowired
    CommentsService commentsService;

    @PostMapping("ticket/{ticketId}/comments")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Comment> postComment(@PathVariable Long ticketId,
                                               @RequestBody CreateCommentRequest request){
        return ResponseEntity.ok(commentsService.postComment(ticketId,request));

    }

    @GetMapping("tickets/{ticketId}/comments")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<Comment>> getComments(@PathVariable Long ticketId){
        return ResponseEntity.ok(commentsService.getComments(ticketId));
    }





}
