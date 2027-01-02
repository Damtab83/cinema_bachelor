package com.dam.cinema.dtos.responses;

public record ReservationResponseDto(
        Long reservationId,
        Long userCustomId,
        int numberPlace,
        Long sessionId
) {
}
