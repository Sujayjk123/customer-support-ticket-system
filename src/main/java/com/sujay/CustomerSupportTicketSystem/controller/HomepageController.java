package com.sujay.CustomerSupportTicketSystem.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomepageController {

    @GetMapping("/")
    public String greet(){
        return "WELCOME TO MY CUSTOMER SUPPORT TICKET SYSTEM USE WITH POSTMAN!!";
    }
}
