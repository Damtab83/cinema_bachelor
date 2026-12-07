package com.dam.cinema.dtos.requests;

public record PlaceRequestDto(
        int reservedPlace,
        int vacantPlace
) {
}
