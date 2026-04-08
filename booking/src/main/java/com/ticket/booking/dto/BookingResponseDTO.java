package com.ticket.booking.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record BookingResponseDTO(
        Long id,
        String eventName,
        String venueName,
        String venueAddress,
        LocalDate eventDate,
        Long NumberOfTickets,
        BigDecimal TotalPrice,
        List<String> seats
) {
}
