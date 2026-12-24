package com.dam.cinema.dtos.responses;

import java.time.LocalDateTime;
import java.time.LocalTime;

public record SessionResponseDto(
        Long sessionId,
        String sessionDuration,
        LocalDateTime sessionDate,
        FilmResponseDto filmId
) {
}
