package com.ticket.event.dto;

import com.ticket.event.model.Events;

public record SeatsResponseDTO(
        Long id,
        Long eventId,
        String seatNumber,
        String status
) {
}
