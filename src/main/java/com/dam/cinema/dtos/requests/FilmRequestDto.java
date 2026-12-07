package com.dam.cinema.dtos.requests;

import java.time.LocalTime;

public record FilmRequestDto(
        String name,
        String synopsis,
        LocalTime duration
) {
}
