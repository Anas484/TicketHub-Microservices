package com.ticket.event.model;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "events")
public class Events {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String eventName;

    private String venueName;

    private String venueAddress;

    private LocalDate eventDate;

    private BigDecimal ticketPrice;

    private Long totalTickets;

    private Long availableTickets = totalTickets;
}
