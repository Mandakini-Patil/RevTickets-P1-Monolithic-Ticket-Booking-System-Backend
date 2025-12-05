package com.revtickets.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;

    private String title;

    private String category;

    private String description;

    @OneToMany(mappedBy = "event")
    private List<Showtime> showtimes;
}
