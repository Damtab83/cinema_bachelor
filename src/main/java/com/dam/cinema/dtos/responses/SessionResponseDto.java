package com.dam.cinema.dtos.responses;


import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public record SessionResponseDto(
        Long sessionId,
        LocalDateTime sessionDate,
        int totalPlaces,
        List<ReservationResponseDto> reservations,
        FilmResponseDto filmId
) {
}
