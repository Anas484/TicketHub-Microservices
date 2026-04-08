package com.ticket.booking.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EventsResponseDTO(
        Long eventId,

        String eventName,

        String venueName,

        String venueAddress,

        LocalDate eventDate,

        BigDecimal ticketPrice,

        Long totalTickets
) {
}
