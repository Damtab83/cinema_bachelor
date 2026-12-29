package com.dam.cinema.dtos.mappers;

import com.dam.cinema.dtos.requests.SessionRequestDto;
import com.dam.cinema.dtos.responses.SessionResponseDto;
import com.dam.cinema.entities.Session;
import org.springframework.stereotype.Component;

@Component
public class SessionMapper {

    private final FilmMapper filmMapper;
    private final ReservationMapper reservationMapper;

    public SessionMapper(FilmMapper filmMapper, ReservationMapper reservationMapper) {

        this.filmMapper = filmMapper;
        this.reservationMapper = reservationMapper;
    }

    public Session toEntity(SessionRequestDto dto) {
        Session session = new Session();
        session.setSessionDate(dto.sessionDate());
        session.setTotalPlaces(dto.totalPlaces());
        session.setFilmId(dto.filmId());
        return session;
    }

    public SessionResponseDto toResponseDto(Session session) {
        return new SessionResponseDto(
                session.getSessionId(),
                session.getSessionDate(),
                session.getTotalPlaces(),
                session.getReservations()
                        .stream()
                        .map(reservationMapper::toResponseDto)
                        .toList(),
                filmMapper.toResponseDto(session.getFilmId())
        );
    }
}
