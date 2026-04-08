package com.ticket.event.repository;


import com.ticket.event.model.Events;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EventsRepo extends JpaRepository<Events, Long> {

    Optional<Events> findByEventName(String eventName);

    List<Events> findAllByIdIn(List<Long> eventIds);
}
