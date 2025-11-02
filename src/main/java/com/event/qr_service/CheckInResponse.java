package com.event.qr_service;

/**
 * A Data Transfer Object (DTO) that represents the JSON response
 * sent back after a check-in attempt.
 */
public class CheckInResponse {
    private String message;

    public CheckInResponse(String message) {
        this.message = message;
    }

    // Getter and Setter are needed for JSON serialization
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}