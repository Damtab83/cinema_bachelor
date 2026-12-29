package com.dam.cinema.dtos.mappers;

import com.dam.cinema.dtos.requests.ReservationRequestDto;
import com.dam.cinema.dtos.responses.ReservationResponseDto;
import com.dam.cinema.entities.Reservation;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper {

    public Reservation toEntity (ReservationRequestDto dto) {
        Reservation reservation = new Reservation();
        reservation.setUserCustomId(dto.userCustomId());
        reservation.setNumberPlace(dto.numberPlace());
        reservation.setSession(dto.sessionId());
        return reservation;
    }

    public ReservationResponseDto toResponseDto(Reservation reservation) {
        return new ReservationResponseDto(
                reservation.getReservationId(),
                reservation.getUserCustomId().getUserCustomId(),
                reservation.getNumberPlace(),
                reservation.getSession().getSessionId()
        );
    }
}
