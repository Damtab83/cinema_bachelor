package com.dam.cinema.controllers;


import com.dam.cinema.dtos.requests.ReservationRequestDto;
import com.dam.cinema.dtos.responses.ReservationResponseDto;
import com.dam.cinema.services.ReservationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservation")
@RequiredArgsConstructor
@Slf4j
public class ReservationController {

    //Differents routing for Reservation
    private ReservationService reservationService;

    //Get All Reservation
    @GetMapping
    public ResponseEntity<List<ReservationResponseDto>> getAllReservation() {
        List<ReservationResponseDto> myReservations = reservationService.getAllReservation();
        log.info("Requête GET terminée : {} réservation(s) récupée(s)",
                myReservations.size());
        return ResponseEntity.ok(myReservations);
    }

    //GetReservation By Id
    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponseDto> getReservationById(@PathVariable Long id) {
        ReservationResponseDto myReservation = reservationService.getReservationById(id);
        if(myReservation == null) {
            return ResponseEntity.notFound().build();
        }
        log.info("Requête GET reçue : récupération de la réservation ID={}", id);
        return ResponseEntity.ok(myReservation);
    }

    //Create Reservation
    @PostMapping
    public ResponseEntity<ReservationResponseDto> createReservation(@RequestBody ReservationRequestDto requestDto) {
        ReservationResponseDto savedRequest = reservationService.createReservation(requestDto);
        log.info("Requête POST terminée : réservation ID={}",
                savedRequest.reservationId());
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRequest);
    }

    //Delete Reservation By Id
    @DeleteMapping("/{id}")
    public void deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservationById(id);
        log.info("Requête DELETE terminée : réservation ID={} supprimée", id);
    }

    //Update Reservation
    @PutMapping("/{id}")
    public ResponseEntity<ReservationResponseDto> updatedReservation(@RequestBody ReservationRequestDto newDto, @PathVariable Long id) {
        ReservationResponseDto reservationUpdate = reservationService.updatedReservation(newDto, id);
        log.info("Requête PUT terminée : réservation ID={} modifiée", id);
        return ResponseEntity.ok(reservationUpdate);
    }
}
