package com.ticket.event.dto;

public record SeatsRequestDTO(
        Long eventId,
        String seatNumber,
        String status
) {
}
