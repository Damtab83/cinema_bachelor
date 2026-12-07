package com.dam.cinema.dtos.responses;

import java.time.LocalDateTime;
import java.time.LocalTime;

public record SessionResponseDto(
        Long sessionId,
        LocalTime sessionDuration,
        LocalDateTime sessionDate,
        FilmResponseDto filmId
) {
}
