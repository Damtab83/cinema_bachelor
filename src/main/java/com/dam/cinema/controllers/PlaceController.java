package com.dam.cinema.controllers;


import com.dam.cinema.dtos.requests.PlaceRequestDto;
import com.dam.cinema.dtos.responses.PlaceResponseDto;
import com.dam.cinema.services.PlaceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/place")
@RequiredArgsConstructor
@Slf4j
public class PlaceController {

    //Differents routing for Places
    private PlaceService placeService;

    //Get List of Places
    @GetMapping
    public ResponseEntity<List<PlaceResponseDto>> getAllPlaces() {
        List<PlaceResponseDto> myPlaces = placeService.getAllPlaces();
        log.info("Requête GET terminée : {} place(s) récupée(s)",
                myPlaces.size());
        return ResponseEntity.ok(myPlaces);
    }

    //Get Place By Id
    @GetMapping("/{id}")
    public ResponseEntity<PlaceResponseDto> getPlaceById(@PathVariable Long id) {
        PlaceResponseDto myPlace = placeService.getPlaceById(id);
        log.info("Requête GET reçue : récupération de la place ID={}", id);
        return ResponseEntity.ok(myPlace);
    }

    //Create Place
    @PostMapping
    public ResponseEntity<PlaceResponseDto> createPlace(@RequestBody PlaceRequestDto requestDto) {
        PlaceResponseDto savedRequest = placeService.createPlace(requestDto);
        log.info("Requête POST terminée : commande ID={}",
                savedRequest.placeId());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedRequest);
    }

    //Delete Place By Id
    @DeleteMapping("/{id}")
    public void deletePlace(@PathVariable Long id) {
        placeService.deletePlaceById(id);
        log.info("Requête DELETE terminée : commande ID={} supprimée", id);
    }

    //Updated Place
    @PutMapping("/{id}")
    public ResponseEntity<PlaceResponseDto> updatePlace(@RequestBody PlaceRequestDto newDto, Long id) {
        PlaceResponseDto placeUpdate = placeService.updatedPlace(newDto, id);
        log.info("Requête PUT terminée : place ID={} modifiée", id);
        return ResponseEntity.ok(placeUpdate);
    }
}
