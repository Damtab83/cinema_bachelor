package com.dam.cinema.serviceTest;

import com.dam.cinema.dtos.mappers.FilmMapper;
import com.dam.cinema.dtos.requests.FilmRequestDto;
import com.dam.cinema.dtos.responses.FilmResponseDto;
import com.dam.cinema.entities.Film;
import com.dam.cinema.exception.ResourceNotFoundException;
import com.dam.cinema.repositories.FilmRepository;
import com.dam.cinema.services.FilmService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class FilmServiceTest {

    @Mock
    private FilmRepository filmRepository;
    @Mock
    private FilmMapper filmMapper;
    @InjectMocks
    private FilmService filmService;

    private Film filmTest1;
    private Film filmTest2;
    private List<Film> listFilmTest;


    @BeforeEach
    public void initializeFilm() {
        filmTest1 = new Film();
        filmTest1.setFilmId(10L);
        filmTest1.setName("Dune");
        filmTest1.setSynopsis("Ce film parle d'une guerre interstellaire pour le contrôle de la planète Dune");
        filmTest1.setDuration("2:30:00");

        filmTest2 = new Film();
        filmTest2.setFilmId(20L);
        filmTest2.setName("GhostBuster");
        filmTest2.setSynopsis("C'est l'histoire de scientifiques qui chassent des fantômes");
        filmTest2.setDuration("1:40:00");

        listFilmTest = new ArrayList<>();
        listFilmTest.add(filmTest1);
        listFilmTest.add(filmTest2);
    }

    @Test
    public void getAllFilms_shouldReturnList() throws Exception {
        FilmResponseDto response1 = new FilmResponseDto(
                10L,
                "Dune",
                "Ce film parle d'une guerre interstellaire pour le contrôle de la planète Dune",
                "2:30:00"
        );

        FilmResponseDto response2 = new FilmResponseDto(
                20L,
                "GhostBuster",
                "C'est l'histoire de scientifiques qui chassent des fantômes",
                "1:40:00"
        );
        Mockito.when(filmRepository.findAll()).thenReturn(listFilmTest);
        Mockito.when(filmMapper.toResponseDto(filmTest1))
                .thenReturn(response1);

        Mockito.when(filmMapper.toResponseDto(filmTest2))
                .thenReturn(response2);

        List<FilmResponseDto> result = filmService.getAllFilms();
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(10L, result.get(0).filmId());
        assertEquals(20L, result.get(1).filmId());
        assertEquals("Dune", result.get(0).name());
        assertEquals("GhostBuster", result.get(1).name());
    }

    @Test
    public void getFilmById_shouldReturnFilm_whenFilmExist() throws Exception {
        FilmResponseDto response = new FilmResponseDto(
                10L,
                "Dune",
                "Ce film parle d'une guerre interstellaire pour le contrôle de la planète Dune",
                "2:30:00"
        );

        Mockito.when(filmRepository.findById(10L))
                .thenReturn(Optional.of(filmTest1));

        Mockito.when(filmMapper.toResponseDto(filmTest1))
                .thenReturn(response);

        FilmResponseDto filmResult = filmService.getFilmById(10L);

        assertNotNull(filmResult);
        assertEquals(10L, filmResult.filmId());
        assertEquals("Dune", filmResult.name());
        assertEquals("2:30:00", filmResult.duration());

        Mockito.verify(filmRepository).findById(10L);
    }

    @Test
    public void getFilmById_shouldReturnFalse_whenFilmNotExist() throws Exception {
        Mockito.when(filmRepository.findById(99L))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> filmService.getFilmById(99L)
        );

        assertEquals("Aucun film trouvé avec l'id : 99", exception.getMessage());

        Mockito.verify(filmRepository).findById(99L);
    }

    @Test
    public void createFilm_shouldReturn201_whenCreated() throws Exception {
        FilmRequestDto request = new FilmRequestDto(
                "Seven",
                "Histoire policière",
                "01:45:00"

        );
        Film film = new Film();
        film.setFilmId(30L);
        film.setName("Seven");
        film.setSynopsis("Histoire policière");
        film.setDuration("01:45:00");

        FilmResponseDto response = new FilmResponseDto(
                30L,
                "Seven",
                "Histoire policière",
                "01:45:00"
        );

        Mockito.when(filmMapper.toEntity(request))
                .thenReturn(film);

        Mockito.when(filmRepository.save(film))
                .thenReturn(film);

        Mockito.when(filmMapper.toResponseDto(film))
                .thenReturn(response);

        FilmResponseDto result = filmService.createFilm(request);

        assertNotNull(result);
        assertEquals(30L, result.filmId());
        assertEquals("Seven", result.name());

        Mockito.verify(filmRepository).save(film);
    }

    @Test
    public void deleteCarById_shouldDeleteCar_whenFilmExist() throws Exception {

        Mockito.when(filmRepository.findById(10L))
                .thenReturn(Optional.of(filmTest1));
        filmService.deleteFilmByID(10L);

        Mockito.verify(filmRepository).findById(10L);

        Mockito.verify(filmRepository).delete(filmTest1);
    }

    @Test
    public void deleteOrderById_shouldNotDeleteFilm_whenFilmNotExist() throws Exception {
        Mockito.when(filmRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> filmService.deleteFilmByID(99L)
        );

        Mockito.verify(filmRepository, Mockito.never())
                .delete(Mockito.any(Film.class));

    }

}
