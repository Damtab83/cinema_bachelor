package com.dam.cinema.dtos.responses;

import com.dam.cinema.entities.Role;

public record UserCustomResponseDto(
        Long userCustomId,
        String firstname,
        String lastname,
        String email,
        Role role
) {
}
