package com.dam.cinema.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Getter
@Setter
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sessionId;
    private LocalTime sessionDuration;
    private LocalDateTime sessionDate;

    @OneToOne
    @JoinColumn(name = "filmId")
    private Film filmId;
}
