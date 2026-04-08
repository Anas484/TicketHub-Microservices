package com.ticket.booking.dto;

import java.time.LocalDate;
import java.util.List;

public record RequestBookingDto(
        Long id,
        List<SeatsCheckAvalability> seats
) {
}
