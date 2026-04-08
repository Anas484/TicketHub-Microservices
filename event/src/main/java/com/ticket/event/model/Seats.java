package com.ticket.event.model;


import com.ticket.event.model.Enum.SeatStatus;
import jakarta.persistence.*;
import jdk.jfr.Event;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "seats",
        indexes = {
                @Index(name = "idx_event_seat", columnList = "event_id, seat_number")
        })
public class Seats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id")
    private Events event;

    private String seatNumber;

    @Enumerated(EnumType.STRING)
    private SeatStatus status;

}
