package com.ticket.booking.service;


import com.ticket.booking.dto.BookingResponseDTO;
import com.ticket.booking.dto.RequestBookingDto;
import com.ticket.booking.dto.SeatsCheckAvalability;
import com.ticket.booking.feign.EventFeignClient;
import com.ticket.booking.dto.EventsResponseDTO;
//import com.ticket.booking.feign.SeatsFeignCient;
import com.ticket.booking.model.Booking;
import com.ticket.booking.model.SeatStatus;
import com.ticket.booking.repository.BookingRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@Service
@Slf4j
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepo bookingRepo;
    private final EventFeignClient eventFeignClient;
//    private final SeatsFeignCient seatsFeignCient;
    private final RedisService redisService;

    //Book an event
    @Transactional
    public String bookEvent(RequestBookingDto requestBookingDto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        List<String> userRoles = authentication.getAuthorities().stream()
                .map(auth -> auth.getAuthority())
                .toList();
//        if (!userRoles.contains("ROLE_USER")) {
//            throw new RuntimeException("Unauthorized booking attempt");
//        }
        Long id = requestBookingDto.id();
        List<SeatsCheckAvalability> seats = requestBookingDto.seats();
        List<String> seatNumbers = seats.stream().map(SeatsCheckAvalability::seatNumber).toList();
        Boolean lockAcquired  = redisService.lockSeatsIfAbsent(id, seatNumbers);
        long numOfTickets = seats.size();
        Map<String, Boolean> validationResponse = eventFeignClient.validateSeatAvailability(seats, id);
        if(!lockAcquired || validationResponse.containsValue(false)){
            throw new RuntimeException("Seats are currently locked. Please try again later.");
        }
        try {

            for (Map.Entry<String, Boolean> entry : validationResponse.entrySet()) {
                if (!entry.getValue()) {
                    throw new RuntimeException("Seat " + entry.getKey() + " is not available for booking.");
                }
            }
            EventsResponseDTO eventResponseDTO = eventFeignClient.getEventById(id);
            if (eventResponseDTO == null) {
                throw new RuntimeException("Event not found with id: " + id);
            }
            if (eventResponseDTO.totalTickets() < numOfTickets || numOfTickets <= 0) {
                throw new RuntimeException("Not enough tickets available for Id: " + id + ". Available tickets: " + eventResponseDTO.totalTickets());
            }
            Long totalTickets = eventResponseDTO.totalTickets() - numOfTickets;
            BigDecimal totalPrice =
                    eventResponseDTO.ticketPrice()
                            .multiply(BigDecimal.valueOf(numOfTickets));
            // Update seat status to BOOKED
            eventFeignClient.updateSeatStatus(id, seatNumbers, SeatStatus.BOOKED);
            // Update available tickets in the event service
            eventFeignClient.updateEvent(eventResponseDTO.eventId(), totalTickets);
            Booking book = new Booking();
            book.setEventId(eventResponseDTO.eventId());
            book.setNoOfTickets((numOfTickets));
            book.setTotalPrice(totalPrice);
            book.setSeatNumbers(seats.stream().map(SeatsCheckAvalability::seatNumber).toList());
            book.setUserName(username);
            // Save Booking
            bookingRepo.save(book);
            log.info("Booking successful for user: {} for event: {} with seats: {}", username, eventResponseDTO.eventName(), seatNumbers);

            return eventResponseDTO.eventName();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            redisService.unlockSeats(id, seatNumbers);
        }
    }


    //Get All User Bookings
    public List<BookingResponseDTO> getUserAllBookings(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        List<Booking> bookings = bookingRepo.findAllByUserName(userName);
        List<Long> eventIds = bookings.stream()
                .map(Booking::getEventId)
                .distinct()
                .toList();
        List<EventsResponseDTO> events = eventFeignClient.getAllEventsByIds(eventIds);
        Map<Long, EventsResponseDTO> eventMap = events.stream()
                .collect(Collectors.toMap(EventsResponseDTO::eventId, e -> e));
        return bookings.stream().map(booking ->{
            EventsResponseDTO event = eventMap.get(booking.getEventId());
            return new BookingResponseDTO(
                    booking.getId(),
                    event != null ? event.eventName() : null,
                    event != null ? event.venueName() : null,
                    event != null ? event.venueAddress() : null,
                    event != null ? event.eventDate() : null,
                    booking.getNoOfTickets(),
                    booking.getTotalPrice(),
                    booking.getSeatNumbers()
            );
        }).toList();

    }

}
