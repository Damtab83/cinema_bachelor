package com.dam.cinema.dtos.requests;

public record RegisterRequestDto(
        String firstname,
        String lastname,
        String email,
        String password
) {
}
