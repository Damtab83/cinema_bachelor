package com.dam.cinema.services;

import com.dam.cinema.dtos.mappers.PlaceMapper;
import com.dam.cinema.dtos.requests.PlaceRequestDto;
import com.dam.cinema.dtos.responses.PlaceResponseDto;
import com.dam.cinema.entities.Place;
import com.dam.cinema.exception.ResourceNotFoundException;
import com.dam.cinema.repositories.PlaceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PlaceService {

    //Create CRUD for Place
    private final PlaceRepository placeRepository;
    private final PlaceMapper placeMapper;

    //Get List of Place
    public List<PlaceResponseDto> getAllPlaces() {
        log.info("Listes des places récupérées");
        return placeRepository.findAll()
                .stream()
                .map(placeMapper::toResponseDto)
                .toList();
    }

    //Get Place By Id
    public PlaceResponseDto getPlaceById(Long id) {
        log.info("Place récupérée avec le numéro : " + id);
        return placeRepository.findById(id)
                .map(placeMapper::toResponseDto)
                .orElseThrow(()-> {
                    return new ResourceNotFoundException("Place non valide avec le numéro  : " + id);
                });
    }

    //Create Place
    @Transactional
    public PlaceResponseDto createPlace(PlaceRequestDto dto) {
        Place place = placeMapper.toEntity(dto);
        Place savedPlace = placeRepository.save(place);
        log.info("Place créée");
        return placeMapper.toResponseDto(savedPlace);
    }

    //Delete Place By Id
    public void deletePlaceById(Long id) {
        Place place = placeRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("L'élément a supprimé n'existe pas"));
        log.info("Place supprimée");
        placeRepository.delete(place);
    }

    //Update Place
    @Transactional
    public PlaceResponseDto updatedPlace(PlaceRequestDto dto, Long id) {
        Place existedPlace = placeRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("L'élément a modifié n'existe pas"));
        Place updatedPlace = placeMapper.toEntity(dto);
        existedPlace.setReservedPlace(updatedPlace.getReservedPlace());
        existedPlace.setVacantPlace(updatedPlace.getVacantPlace());

        Place savedPlace = placeRepository.save(existedPlace);
        log.info("Place modifiée");
        return placeMapper.toResponseDto(savedPlace);
    }
}
