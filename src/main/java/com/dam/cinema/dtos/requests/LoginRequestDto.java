package com.dam.cinema.dtos.requests;

public record LoginRequestDto(
        String email,
        String password
) {
}
