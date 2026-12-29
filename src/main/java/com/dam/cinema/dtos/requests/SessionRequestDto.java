package com.dam.cinema.dtos.requests;

import com.dam.cinema.entities.Film;
import com.dam.cinema.entities.Reservation;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public record SessionRequestDto(
        LocalDateTime sessionDate,
        int totalPlaces,
        Film filmId
) {
}
