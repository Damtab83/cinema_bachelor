package com.dam.cinema.services;

import com.dam.cinema.dtos.mappers.ReservationMapper;
import com.dam.cinema.dtos.requests.ReservationRequestDto;
import com.dam.cinema.dtos.responses.ReservationResponseDto;
import com.dam.cinema.entities.Reservation;
import com.dam.cinema.exception.ResourceNotFoundException;
import com.dam.cinema.repositories.ReservationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReservationService {

    //Create CRUD for Reservation
    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    //Get List of Reservation
    public List<ReservationResponseDto> getAllReservation() {
        log.info("Listes des Réservations récupérées");
        return reservationRepository.findAll()
                .stream()
                .map(reservationMapper::toResponseDto)
                .toList();
    }

    //Get Reservation By Id
    public ReservationResponseDto getReservationById(Long id) {
        log.info("Réservation récupérée avec le numéro : " + id);
        return reservationRepository.findById(id)
                .map(reservationMapper::toResponseDto)
                .orElseThrow(()-> {
                    return new ResourceNotFoundException("Reservation non trouvée");
                });
    }

    //Create Reservation
    @Transactional
    public ReservationResponseDto createReservation(ReservationRequestDto dto) {
        Reservation reservation = reservationMapper.toEntity(dto);
        Reservation savedReservation = reservationRepository.save(reservation);
        log.info("Réservation créée");
        return reservationMapper.toResponseDto(savedReservation);
    }

    //Delete Reservation By Id
    public void deleteReservationById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("l'élément a supprimé n'existe pas"));
        log.info("Réservation supprimée");
        reservationRepository.delete(reservation);
    }

    //Update Reservation
    @Transactional
    public ReservationResponseDto updatedReservation(ReservationRequestDto dto, Long id) {
        Reservation existedReservation = reservationRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("L'élément a modifié n'existe pas"));
        Reservation updatedReservation = reservationMapper.toEntity(dto);
        existedReservation.setNumberPlace(updatedReservation.getNumberPlace());
        existedReservation.setUserCustomId(updatedReservation.getUserCustomId());
        existedReservation.setSession(updatedReservation.getSession());

        Reservation savedReservation = reservationRepository.save(existedReservation);
        log.info("Reservation modifiée");
        return reservationMapper.toResponseDto(savedReservation);
    }
}
