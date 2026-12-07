package com.dam.cinema.dtos.responses;

import java.time.LocalTime;

public record FilmResponseDto(
        Long filmId,
        String name,
        String synopsis,
        LocalTime duration
) {
}
