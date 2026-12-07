package com.dam.cinema.dtos.mappers;

import com.dam.cinema.dtos.requests.PlaceRequestDto;
import com.dam.cinema.dtos.responses.PlaceResponseDto;
import com.dam.cinema.entities.Place;
import org.springframework.stereotype.Component;

@Component
public class PlaceMapper {

    public Place toEntity(PlaceRequestDto dto) {
        Place place = new Place();
        place.setReservedPlace(dto.reservedPlace());
        place.setVacantPlace(dto.vacantPlace());
        return place;
    }

    public PlaceResponseDto toResponseDto(Place place) {
        return  new PlaceResponseDto(
                place.getPlaceId(),
                place.getReservedPlace(),
                place.getVacantPlace()
        );
    }
}
