package com.ticket.event.controller;


import com.ticket.event.dto.EventsRequestDTO;
import com.ticket.event.dto.EventsResponseDTO;
import com.ticket.event.service.EventsService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/events")
public class EventsController {

    private final EventsService eventService;


//    @PreAuthorize("hasRole('ADMIN')")
//    @GetMapping("/test")
//    public String test(){
//        return eventService.test();
//    }


    @GetMapping("/all")
    public List<EventsResponseDTO> getAllEvents(){
        return eventService.getAllEvents();
    }

    @GetMapping("/by-name/{eventName}")
    public EventsResponseDTO getEventByName(@PathVariable String eventName){
        return eventService.getEventByName(eventName);
    }

    @GetMapping("/{id}")
    public EventsResponseDTO getEventById(@PathVariable Long id){
        return eventService.getEventById(id);
    }

    @PostMapping("/create-event")
    public EventsResponseDTO createEvent(@RequestBody EventsRequestDTO request){
        return eventService.createEvent(request);
    }


    @PutMapping("/update/{id}")
    public void updateEvent(@PathVariable Long id, @RequestBody Long numOfTickets){
        eventService.updateTotalTickets(id, numOfTickets);
    }


    @DeleteMapping("/delete/{id}")
    public String deleteEvent(@PathVariable Long id){
        eventService.deleteEvent(id);
        return "Event with id: " + id + " has been deleted successfully";
    }

    @PostMapping("/get-All-Events-By-Ids")
    public List<EventsResponseDTO> getAllEventsByIds(@RequestBody List<Long> eventIds){
        return eventService.getAllEventsByIds(eventIds);
    }

}
