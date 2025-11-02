package com.event.qr_service;

import java.util.UUID;

/**
 * A Data Transfer Object (DTO) that represents the JSON body
 * of a check-in request.
 */
public class CheckInRequest {
    private UUID ticketId;

    // Getters and Setters are needed for JSON deserialization
    public UUID getTicketId() {
        return ticketId;
    }

    public void setTicketId(UUID ticketId) {
        this.ticketId = ticketId;
    }
}