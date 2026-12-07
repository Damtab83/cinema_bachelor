package com.dam.cinema.dtos.responses;

public record PlaceResponseDto(
        Long placeId,
        int reservedPlace,
        int vacantPlace
) {
}
