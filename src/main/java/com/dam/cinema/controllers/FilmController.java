package com.dam.cinema.controllers;


import com.dam.cinema.dtos.requests.FilmRequestDto;
import com.dam.cinema.dtos.responses.FilmResponseDto;
import com.dam.cinema.services.FilmService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/film")
@RequiredArgsConstructor
@Slf4j
public class FilmController {

    //Differents routing for Films
    private FilmService filmService;

    //GET List of Films
    @GetMapping
    public ResponseEntity<List<FilmResponseDto>> getAllFilms() {
        List<FilmResponseDto> myFilms = filmService.getAllFilms();
        log.info("Requête GET terminée : {} film(s) récupé(s)",
                myFilms.size());
        return ResponseEntity.ok(myFilms);
    }

    //Get Film By Id
    @GetMapping("/{id}")
    public ResponseEntity<FilmResponseDto> getFilmById(@PathVariable Long id) {
        FilmResponseDto myFilm = filmService.getFilmById(id);
        if(myFilm == null) {
            return ResponseEntity.notFound().build();
        }
        log.info("Requête GET reçue : récupération de film ID={}", id);
        return ResponseEntity.ok(myFilm);
    }

    //Create Film
    @PostMapping
    public ResponseEntity<FilmResponseDto> createFilm(@RequestBody FilmRequestDto requestDto) {
        FilmResponseDto savedRequest = filmService.createFilm(requestDto);
        log.info("Requête Post terminée");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedRequest);
    }

    //Delete Film By Id
    @DeleteMapping("/{id}")
    public void deleteFilm(@PathVariable Long id) {
        filmService.deleteFilmByID(id);
        log.info("Requête DELETE terminée");
    }

}
