package com.dam.cinema.dtos.requests;

import com.dam.cinema.entities.Film;

import java.time.LocalDateTime;
import java.time.LocalTime;

public record SessionRequestDto(
        String sessionDuration,
        LocalDateTime sessionDate
) {
}
