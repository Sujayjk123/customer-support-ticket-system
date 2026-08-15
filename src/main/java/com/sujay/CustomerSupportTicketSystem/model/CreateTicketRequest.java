package com.sujay.CustomerSupportTicketSystem.model;

public class CreateTicketRequest {
    private String title;
    private String description;
    private String priority;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public CreateTicketRequest(String title, String description, String priority) {
        this.title = title;
        this.description = description;
        this.priority = priority;
    }
}
