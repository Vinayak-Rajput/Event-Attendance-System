package com.event.qr_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

public interface TicketRepository extends JpaRepository<Ticket, UUID> {
    @Modifying
    @Transactional
    @Query("UPDATE Ticket t SET t.status = 'attended' WHERE t.ticketId = :ticketId AND t.status = 'not_attended'")
    int checkInTicket(@Param("ticketId") UUID ticketId);
}