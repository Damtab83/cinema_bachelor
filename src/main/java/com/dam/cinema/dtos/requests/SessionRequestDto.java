package com.dam.cinema.dtos.requests;

import com.dam.cinema.entities.Film;

import java.time.LocalDateTime;

public record SessionRequestDto(
        LocalDateTime sessionDate,
        int totalPlaces,
        Film filmId
) {
}
