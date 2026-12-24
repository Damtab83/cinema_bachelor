package com.dam.cinema.serviceTest;

import com.dam.cinema.dtos.mappers.PlaceMapper;
import com.dam.cinema.entities.Place;
import com.dam.cinema.repositories.PlaceRepository;
import com.dam.cinema.services.PlaceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class PlaceServiceTest {

    @Mock
    private PlaceRepository placeRepository;
    @Mock
    private PlaceMapper placeMapper;
    @InjectMocks
    private PlaceService placeService;

    private Place placeTest1;
    private Place placeTest2;
    private List<Place> listPlaceTest;

    @BeforeEach
    public void initializePlace() {
        placeTest1 = new Place();
        placeTest1.setPlaceId(10L);
        placeTest1.setReservedPlace(6);
    }
}
