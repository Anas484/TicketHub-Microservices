package com.ticket.event.repository;

import com.ticket.event.model.Seats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SeatsRepo extends JpaRepository<Seats, Long> {

    Optional<Seats> findBySeatNumberAndEvent_Id(String seatNumber, Long eventId);

    List<Seats> findAllByEvent_Id(Long eventId);

    List<Seats> findAllBySeatNumberInAndEvent_Id(List<String> seatNumbers, Long eventId);
}