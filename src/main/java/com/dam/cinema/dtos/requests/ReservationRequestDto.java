package com.dam.cinema.dtos.requests;

import com.dam.cinema.entities.Place;
import com.dam.cinema.entities.Session;
import com.dam.cinema.entities.UserCustom;

public record ReservationRequestDto(
        UserCustom userCustomId,
        int numberPlace,
        Session sessionId
) {
}
