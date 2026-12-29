package com.dam.cinema.services;

import com.dam.cinema.dtos.mappers.SessionMapper;
import com.dam.cinema.dtos.requests.SessionRequestDto;
import com.dam.cinema.dtos.responses.SessionResponseDto;
import com.dam.cinema.entities.Session;
import com.dam.cinema.exception.ResourceNotFoundException;
import com.dam.cinema.repositories.SessionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class SessionService {

    //Create CRUD for Session
    private final SessionRepository sessionRepository;
    private final SessionMapper sessionMapper;

    //Get List of Session
    public List<SessionResponseDto> getAllSession() {
        log.info("Listes des Séances récupérées");
        return sessionRepository.findAll()
                .stream()
                .map(sessionMapper::toResponseDto)
                .toList();
    }

    //Get Session By Id
    public SessionResponseDto getSessionById(Long id) {
        log.info("Séance récupérée avec le numéro : " + id);
        return sessionRepository.findById(id)
                .map(sessionMapper::toResponseDto)
                .orElseThrow(()-> {
                    return new ResourceNotFoundException("Séance non trouvée");
                });
    }

    //Create Session
    @Transactional
    public SessionResponseDto createSession(SessionRequestDto dto) {
        Session session = sessionMapper.toEntity(dto);
        Session savedSession = sessionRepository.save(session);
        log.info("Séance créée");
        return sessionMapper.toResponseDto(savedSession);
    }

    //Delete Session by Id
    public void deleteSessionById(Long id) {
        Session session = sessionRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("L'élément a supprimé n'existe pas"));
        log.info("Séance supprimée");
        sessionRepository.delete(session);
    }

    //Update Session
    @Transactional
    public SessionResponseDto updateSession(SessionRequestDto dto, Long id){
        Session existedSession = sessionRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("L'élément a modifié n'existe pas"));
        Session updatedSession = sessionMapper.toEntity(dto);
        existedSession.setSessionDate(updatedSession.getSessionDate());
        existedSession.setTotalPlaces(updatedSession.getTotalPlaces());
        existedSession.setReservations(updatedSession.getReservations());
        existedSession.setFilmId(updatedSession.getFilmId());

        Session savedSession = sessionRepository.save(existedSession);
        log.info("Séance modifiée");
        return sessionMapper.toResponseDto(savedSession);
    }
}
