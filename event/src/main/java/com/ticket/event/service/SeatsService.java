package com.ticket.event.service;


import com.ticket.event.dto.SeatsCheckAvalability;
import com.ticket.event.dto.SeatsResponseDTO;
import com.ticket.event.model.Enum.SeatStatus;
import com.ticket.event.model.Events;
import com.ticket.event.model.Seats;
import com.ticket.event.repository.EventsRepo;
import com.ticket.event.repository.SeatsRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SeatsService {

    private final SeatsRepo seatsRepo;
    private final EventsRepo eventsRepo;

    //Create Seats for an event
    public void createSeatsForEvent(Long eventId){
        Events event = eventsRepo.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));
        Long totalSeats = event.getTotalTickets();
        List<Seats> seatsList = new ArrayList<>();
        for (int i = 1; i <= totalSeats; i++) {
            Seats seat = new Seats();
            seat.setEvent(event);
            seat.setSeatNumber("A" + i);
            seat.setStatus(SeatStatus.AVAILABLE);
            seatsList.add(seat);
        }
        seatsRepo.saveAll(seatsList);
    }

    //Get All Seats for an Event
    public List<SeatsResponseDTO> getAllSeatsByEventId(Long eventId){
        return seatsRepo.findAllByEvent_Id(eventId)
                .stream()
                .map(seat -> new SeatsResponseDTO(
                        seat.getId(),
                        seat.getEvent().getId(),
                        seat.getSeatNumber(),
                        seat.getStatus().name()
                )).toList();
    }


    //Check Avalability
    public List<SeatsResponseDTO> checkSeatsAvalability(List<SeatsCheckAvalability> seatsCheckAvalability, long eventId){
        List<String> seatNumbers = seatsCheckAvalability.stream()
                .map(SeatsCheckAvalability::seatNumber)
                .toList();
        List<Seats> seatsList = seatsRepo.findAllBySeatNumberInAndEvent_Id(seatNumbers,eventId);
        return seatsList.stream()
                .map(x -> new SeatsResponseDTO(
                        x.getId(),
                        x.getEvent().getId(),
                        x.getSeatNumber(),
                        x.getStatus().name()
                )).toList();
    }

    //Update Seat Status
    public void updateSeatStatus(Long eventId, List<String> seatNumber ,SeatStatus status){
        List<Seats> seats = seatsRepo.findAllBySeatNumberInAndEvent_Id(seatNumber, eventId);
        for (Seats seat : seats) {
            seat.setStatus(status);

        }
        seatsRepo.saveAll(seats);
    }

    //Validate Seats
    public Map<String, Boolean> validateSeats(List<SeatsCheckAvalability> seatsCheckAvalability, long eventId) {
        List<String> seatNumbers = seatsCheckAvalability.stream()
                .map(SeatsCheckAvalability::seatNumber)
                .toList();
        List<Seats> seatsList = seatsRepo.findAllBySeatNumberInAndEvent_Id(seatNumbers,eventId);
        Map<String, Boolean> seatStatusMap = seatsList.stream()
                .collect(Collectors.toMap(
                        Seats::getSeatNumber,
                        seat -> seat.getStatus() == SeatStatus.AVAILABLE
                ));
        return seatStatusMap;
    }



}
