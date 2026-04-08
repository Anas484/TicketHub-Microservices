package com.ticket.event.controller;


import com.ticket.event.dto.SeatsCheckAvalability;
import com.ticket.event.dto.SeatsResponseDTO;
import com.ticket.event.model.Enum.SeatStatus;
import com.ticket.event.service.SeatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/events/seats")
public class SeatsController {

    private final SeatsService seatsService;

    @PostMapping("/create-seat-event/{eventId}")
    public void createSeatForEvent(@PathVariable Long eventId) {
        seatsService.createSeatsForEvent(eventId);
    }

    @GetMapping("/{eventId}/all")
    public List<SeatsResponseDTO> getAllSeatsByEventId(@PathVariable Long eventId) {
        return seatsService.getAllSeatsByEventId(eventId);
    }

    @PutMapping("/update-status/{eventId}/{status}")
    public void updateSeatStatus(@PathVariable Long eventId , @RequestBody List<String> seatNumber, @PathVariable SeatStatus status) {
        seatsService.updateSeatStatus(eventId, seatNumber, status);
    }

    @PostMapping("/validate-availability/{eventId}")
    public Map<String,Boolean> validateSeatAvailability(@RequestBody List<SeatsCheckAvalability> seatsCheckAvalabilities, @PathVariable Long eventId) {
        return seatsService.validateSeats(seatsCheckAvalabilities,eventId);
    }
}
