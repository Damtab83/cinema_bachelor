package com.dam.cinema.dtos.requests;

import com.dam.cinema.entities.Role;

public record UserCustomRequestDto(
        String firstname,
        String lastname,
        String email,
        Role role
) {
}
