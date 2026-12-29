package com.dam.cinema.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Entity
@Getter
@Setter
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sessionId;
    private LocalDateTime sessionDate;

    private int totalPlaces;

    @OneToMany(mappedBy = "seance")
    private List<Reservation> reservations;

    @OneToOne
    @JoinColumn(name = "filmId")
    private Film filmId;
}
