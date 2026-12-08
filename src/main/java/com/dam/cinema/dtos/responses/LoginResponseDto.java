package com.dam.cinema.dtos.responses;

public record LoginResponseDto(
        String token,
        UserCustomResponseDto loginDto
) {
}
