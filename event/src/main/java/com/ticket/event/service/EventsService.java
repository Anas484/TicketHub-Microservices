package com.ticket.event.service;


import com.ticket.event.dto.EventsRequestDTO;
import com.ticket.event.dto.EventsResponseDTO;
import com.ticket.event.model.Events;
import com.ticket.event.repository.EventsRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class EventsService {

    private final EventsRepo eventsRepo;

    //Get All Events
    public List<EventsResponseDTO> getAllEvents(){
        log.info("Getting all events...");
        try {
            return eventsRepo.findAll()
                    .stream()
                    .map(x -> new EventsResponseDTO(
                            x.getId(),
                            x.getEventName(),
                            x.getVenueName(),
                            x.getVenueAddress(),
                            x.getEventDate(),
                            x.getTicketPrice(),
                            x.getTotalTickets()
                    )).toList();
        }catch (Exception e){
            log.error("Error getting all events: {}", e.getMessage());
            throw new RuntimeException("Error getting all events: " + e.getMessage());
        }
    }

    //Get Events by Venue
    public EventsResponseDTO getEventByName(String eventName){
        try {
            return eventsRepo.findByEventName(eventName)
                    .map(x -> new EventsResponseDTO(
                            x.getId(),
                            x.getEventName(),
                            x.getVenueName(),
                            x.getVenueAddress(),
                            x.getEventDate(),
                            x.getTicketPrice(),
                            x.getTotalTickets()
                    )).orElseThrow(() -> new RuntimeException("Event not found with name: " + eventName));
        }catch (Exception e){
            log.error("Error getting event by name: {}", e.getMessage());
            throw new RuntimeException("Error getting event by name: " + e.getMessage());
        }
    }

    //Get Event by ID
    public EventsResponseDTO getEventById(Long id){
        try {
            return eventsRepo.findById(id)
                    .map(x -> new EventsResponseDTO(
                            x.getId(),
                            x.getEventName(),
                            x.getVenueName(),
                            x.getVenueAddress(),
                            x.getEventDate(),
                            x.getTicketPrice(),
                            x.getTotalTickets()
                    )).orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
        }catch (Exception e){
            log.error("Error getting event by id: {}", e.getMessage());
            throw new RuntimeException("Error getting event by id: " + e.getMessage());
        }

    }


    //Create Event
    public EventsResponseDTO createEvent(EventsRequestDTO eventRequest){
        Events isExist = eventsRepo.findByEventName(eventRequest.eventName()).orElse(null);
        if (isExist != null){
            throw new RuntimeException("Event already exists with name: " + eventRequest.eventName());
        }
        Events event = Events.builder()
                .eventName(eventRequest.eventName())
                .venueName(eventRequest.venueName())
                .venueAddress(eventRequest.venueAddress())
                .eventDate(eventRequest.eventDate())
                .ticketPrice(eventRequest.ticketPrice())
                .totalTickets(eventRequest.totalTickets())
                .build();
        eventsRepo.save(event);
        return new EventsResponseDTO(
                event.getId(),
                event.getEventName(),
                event.getVenueName(),
                event.getVenueAddress(),
                event.getEventDate(),
                event.getTicketPrice(),
                event.getTotalTickets()
        );
    }

    //Delete an Event
    public void deleteEvent(Long id){
        if (!eventsRepo.existsById(id)) {
            throw new RuntimeException("Event not found with id: " + id);
        }
        eventsRepo.deleteById(id);
    }

    //Update Events TotalTickets
    public void updateTotalTickets(Long id, Long newTotalTickets) {
        Events event = eventsRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with ID: " + id));
        event.setTotalTickets(newTotalTickets);
        eventsRepo.save(event);
    }

    //Get All Events By Ids
    public List<EventsResponseDTO> getAllEventsByIds(List<Long> eventIds){
        try {
            return eventsRepo.findAllById(eventIds)
                    .stream()
                    .map(x -> new EventsResponseDTO(
                            x.getId(),
                            x.getEventName(),
                            x.getVenueName(),
                            x.getVenueAddress(),
                            x.getEventDate(),
                            x.getTicketPrice(),
                            x.getTotalTickets()
                    )).toList();
        }catch (Exception e){
            log.error("Error getting events by ids: {}", e.getMessage());
            throw new RuntimeException("Error getting events by ids: " + e.getMessage());
        }
    }


//    public String test(){
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        return "Hello, " + authentication.getName() + "! This is a test endpoint.";
//    }
}
