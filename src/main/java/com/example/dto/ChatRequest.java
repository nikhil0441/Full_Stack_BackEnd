package com.example.dto;

public class ChatRequest {
    private String message;   // User ka input message
    private String username;  // Optional: kis user ka message hai

    // Default constructor
    public ChatRequest() {}

    // Parameterized constructor
    public ChatRequest(String message, String username) {
        this.message = message;
        this.username = username;
    }

    // Getters & Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
