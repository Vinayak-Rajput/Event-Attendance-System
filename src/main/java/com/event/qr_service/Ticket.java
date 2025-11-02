package com.event.qr_service;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID ticketId;

    @Column(nullable = false)
    private String status = "not_attended";

    // --- GETTERS AND SETTERS ---

    public UUID getTicketId() {
        return ticketId;
    }

    public void setTicketId(UUID ticketId) {
        this.ticketId = ticketId;
    }

    // This is the method that was missing
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}