package com.revtickets.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Venue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long venueId;

    private String name;

    private String location;

    @OneToMany(mappedBy = "venue")
    private List<Seat> seats;
}
