package com.dam.cinema.services;

import com.dam.cinema.dtos.mappers.FilmMapper;
import com.dam.cinema.dtos.requests.FilmRequestDto;
import com.dam.cinema.dtos.responses.FilmResponseDto;
import com.dam.cinema.entities.Film;
import com.dam.cinema.exception.ResourceNotFoundException;
import com.dam.cinema.repositories.FilmRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FilmService {

    //Create CRUD for Film
    private final FilmRepository filmRepository;
    private  final FilmMapper filmMapper;

    //Get List of Films
    public List<FilmResponseDto> getAllFilms() {
        log.info("Listes des films récupérées");
        return filmRepository.findAll()
                .stream()
                .map(filmMapper::toResponseDto)
                .toList();
    }

    //Get Film by Id
    public FilmResponseDto getFilmById(Long id) {
        log.info("Film récupéré avec le numéro : " + id);
        return filmRepository.findById(id)
                .map(filmMapper::toResponseDto)
                .orElseThrow(()-> {
                    return new ResourceNotFoundException("Aucun film trouvé avec l'id : " + id);
                });
    }

    //Create Film
    @Transactional
    public FilmResponseDto createFilm(FilmRequestDto dto) {
        Film film = filmMapper.toEntity(dto);
        Film savedFilm = filmRepository.save(film);
        log.info("Film créé");
        return filmMapper.toResponseDto(savedFilm);
    }

    //Delete Film By Id
    public void deleteFilmByID(Long id) {
        Film film = filmRepository.findById(id)
                .orElseThrow(()->
                    new ResourceNotFoundException("L'élément a supprimé n'existe pas"));
        log.info("Film supprimé");
        filmRepository.delete(film);
    }
}
