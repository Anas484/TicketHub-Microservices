//package com.ticket.booking.feign;
//
//
//import com.ticket.booking.dto.SeatsCheckAvalability;
//import com.ticket.booking.model.SeatStatus;
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//
//import java.util.List;
//import java.util.Map;
//
//@FeignClient(name = "events" , url = "http://localhost:8082/api/events/seats")
//public interface SeatsFeignCient {
//
//    @GetMapping("/validate-availability/{eventId}")
//    public Map<String,Boolean> validateSeatAvailability(@RequestBody List<SeatsCheckAvalability> seatsCheckAvalabilities, @PathVariable Long eventId);
//
//    @PutMapping("/update-status/{eventId}/{seatNumber}/{status}")
//    public void updateSeatStatus(@PathVariable Long eventId , @PathVariable List<String> seatNumber, @PathVariable SeatStatus status);
//}
