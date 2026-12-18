package com.dam.cinema.controllers;

import com.dam.cinema.dtos.requests.SessionRequestDto;
import com.dam.cinema.dtos.responses.SessionResponseDto;
import com.dam.cinema.services.SessionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seance")
@RequiredArgsConstructor
@Slf4j
public class SessionController {

    //Differents routing for Session
    private SessionService sessionService;

    //Get All Session
    @GetMapping
    public ResponseEntity<List<SessionResponseDto>> getAllSession() {
        List<SessionResponseDto> mySessions = sessionService.getAllSession();
        log.info("Requête GET terminée : {} séance(s) récupée(s)",
                mySessions.size());
        return ResponseEntity.ok(mySessions);
    }

    //Get Session By Id
    @GetMapping("/{id}")
    public ResponseEntity<SessionResponseDto> getSessionById(@PathVariable Long id) {
        SessionResponseDto mySession = sessionService.getSessionById(id);
        if(mySession == null) {
            return ResponseEntity.notFound().build();
        }
        log.info("Requête GET reçue : récupération de la séance ID={}", id);
        return ResponseEntity.ok(mySession);
    }

    //Create Session
    @PostMapping
    public ResponseEntity<SessionResponseDto> createSession(@RequestBody SessionRequestDto requestDto) {
        SessionResponseDto savedSession = sessionService.createSession(requestDto);
        log.info("Requête POST terminée : séance ID={}",
                savedSession.sessionId());
        return ResponseEntity.ok(savedSession);
    }

    //Delete Session By Id
    @DeleteMapping("/{id}")
    public void deleteSession(@PathVariable Long id) {
        sessionService.deleteSessionById(id);
        log.info("Requête DELETE terminée : séance ID={} supprimée", id);
    }

    //Update Session
    @PutMapping("/{id}")
    public ResponseEntity<SessionResponseDto> updatedSession(@RequestBody SessionRequestDto newDto, @PathVariable Long id) {
        SessionResponseDto sessionUpdate = sessionService.updateSession(newDto, id);
        log.info("Requête PUT terminée : séance ID={} modifiée", id);
        return ResponseEntity.ok(sessionUpdate);
    }
}
