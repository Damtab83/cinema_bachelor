package com.dam.cinema.dtos.mappers;

import com.dam.cinema.dtos.requests.SessionRequestDto;
import com.dam.cinema.dtos.responses.SessionResponseDto;
import com.dam.cinema.entities.Session;
import org.springframework.stereotype.Component;

@Component
public class SessionMapper {

    private final FilmMapper filmMapper;

    public SessionMapper(FilmMapper filmMapper) {
        this.filmMapper = filmMapper;
    }

    public Session toEntity(SessionRequestDto dto) {
        Session session = new Session();
        session.setSessionDuration(dto.sessionDuration());
        session.setSessionDate(dto.sessionDate());
        return session;
    }

    public SessionResponseDto toResponseDto(Session session) {
        return new SessionResponseDto(
                session.getSessionId(),
                session.getSessionDuration(),
                session.getSessionDate(),
                filmMapper.toResponseDto(session.getFilmId())
        );
    }
}
