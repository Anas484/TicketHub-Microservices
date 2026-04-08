package com.ticket.booking.controller;


import com.ticket.booking.dto.BookingResponseDTO;
import com.ticket.booking.dto.RequestBookingDto;
import com.ticket.booking.model.Booking;
import com.ticket.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/booking")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/book")
    public void createBooking(@RequestBody RequestBookingDto requestBookingDto) {
        bookingService.bookEvent(requestBookingDto);
    }

    @GetMapping("/get-all-bookings")
    public List<BookingResponseDTO> getAllUserBookings(){
        return bookingService.getUserAllBookings();
    }
}
