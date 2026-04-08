package com.ticket.event.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EventsRequestDTO(
        String eventName,

        String venueName,

        String venueAddress,

        LocalDate eventDate,

        BigDecimal ticketPrice,

        Long totalTickets
) {
}
