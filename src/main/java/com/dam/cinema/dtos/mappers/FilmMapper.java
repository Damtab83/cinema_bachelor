package com.dam.cinema.dtos.mappers;

import com.dam.cinema.dtos.requests.FilmRequestDto;
import com.dam.cinema.dtos.responses.FilmResponseDto;
import com.dam.cinema.entities.Film;
import org.springframework.stereotype.Component;

@Component
public class FilmMapper {

    public Film toEntity(FilmRequestDto dto) {
        Film film = new Film();
        film.setName(dto.name());
        film.setSynopsis(dto.synopsis());
        film.setDuration(dto.duration());
        return film;
    }

    public FilmResponseDto toResponseDto(Film film) {
        return new FilmResponseDto(
                film.getFilmId(),
                film.getName(),
                film.getSynopsis(),
                film.getDuration()
        );
    }
}
