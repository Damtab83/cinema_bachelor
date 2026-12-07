package com.dam.cinema.dtos.requests;

import com.dam.cinema.entities.Film;

import java.time.LocalDateTime;
import java.time.LocalTime;

public record SessionRequestDto(
        LocalTime sessionDuration,
        LocalDateTime sessionDate
) {
}
