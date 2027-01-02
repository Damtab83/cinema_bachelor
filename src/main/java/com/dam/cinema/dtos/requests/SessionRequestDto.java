package com.dam.cinema.dtos.requests;

import com.dam.cinema.entities.Film;

import java.time.LocalDateTime;
import java.util.List;

public record SessionRequestDto(
        LocalDateTime sessionDate,
        int totalPlaces,
        Film filmId
) {
}
