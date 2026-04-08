package com.ticket.booking.feign;

import com.ticket.booking.dto.EventsResponseDTO;
import com.ticket.booking.dto.SeatsCheckAvalability;
import com.ticket.booking.model.SeatStatus;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@FeignClient(name = "events", url = "http://localhost:8082",configuration = FeignConfig.class)
public interface EventFeignClient {

    @GetMapping("/api/events/by-name/{eventName}")
    public EventsResponseDTO getEventByName(@PathVariable String eventName);

    @GetMapping("/api/events/{id}")
    public EventsResponseDTO getEventById(@PathVariable Long id);

    @PutMapping("/api/events/update/{id}")
    public void updateEvent(@PathVariable Long id, @RequestBody Long numOfTickets);

    @PostMapping("/api/events/seats/validate-availability/{eventId}")
    public Map<String,Boolean> validateSeatAvailability(@RequestBody List<SeatsCheckAvalability> seatsCheckAvalabilities, @PathVariable Long eventId);

    @PutMapping("api/events/seats/update-status/{eventId}/{status}")
    public void updateSeatStatus(@PathVariable Long eventId , @RequestBody List<String> seatNumber, @PathVariable SeatStatus status);

    @PostMapping("api/events/get-All-Events-By-Ids")
    public List<EventsResponseDTO> getAllEventsByIds(@RequestBody List<Long> eventIds);

}
