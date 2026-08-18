package com.sujay.CustomerSupportTicketSystem.model;

public class CreateCommentRequest {
    private String message;
    private boolean isInternal;

    public boolean isInternal() {
        return isInternal;
    }

    public void setInternal(boolean internal) {
        isInternal = internal;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
