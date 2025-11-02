package com.event.qr_service;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class TicketController {

    private final TicketRepository ticketRepository;
    private final QRCodeService qrCodeService;

    // Spring automatically injects these dependencies
    public TicketController(TicketRepository ticketRepository, QRCodeService qrCodeService) {
        this.ticketRepository = ticketRepository;
        this.qrCodeService = qrCodeService;
    }

    /**
     * Creates a new ticket, saves it to the DB, and returns its QR code.
     */
    @PostMapping("/api/tickets")
    public ResponseEntity<byte[]> createTicket() {
        // 1. Create a new ticket and save it to the database
        Ticket newTicket = new Ticket();
        Ticket savedTicket = ticketRepository.save(newTicket);

        try {
            // 2. Generate QR code for the new ticket's ID
            String ticketIdStr = savedTicket.getTicketId().toString();
            byte[] qrCodeImage = qrCodeService.generateQRCode(ticketIdStr, 300, 300);

            // 3. Return the image in the response
            return ResponseEntity.ok().contentType(MediaType.IMAGE_PNG).body(qrCodeImage);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Retrieves a list of all tickets in the database.
     */
    @GetMapping("/api/tickets")
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    /**
     * Checks in a ticket based on its ID.
     * This is the core endpoint for the scanner app.
     */
    @PostMapping("/api/checkin")
    public ResponseEntity<CheckInResponse> checkInTicket(@RequestBody CheckInRequest request) {
        // First, check if the ticket even exists at all
        Optional<Ticket> ticketOptional = ticketRepository.findById(request.getTicketId());

        if (ticketOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new CheckInResponse("Error: Invalid Ticket ID"));
        }

        // Now, attempt the atomic update
        try {
            int rowsUpdated = ticketRepository.checkInTicket(request.getTicketId());

            if (rowsUpdated > 0) {
                // Success! The ticket was updated.
                return ResponseEntity.ok(new CheckInResponse("Check-in successful!"));
            } else {
                // The ticket existed, but the update failed, meaning it was already used.
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(new CheckInResponse("Error: Ticket already checked in"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new CheckInResponse("Error: Database error during check-in."));
        }
    }
}