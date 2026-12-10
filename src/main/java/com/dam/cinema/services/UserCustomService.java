package com.dam.cinema.services;

import com.dam.cinema.dtos.mappers.UserCustomMapper;
import com.dam.cinema.dtos.responses.UserCustomResponseDto;
import com.dam.cinema.entities.UserCustom;
import com.dam.cinema.exception.ResourceNotFoundException;
import com.dam.cinema.repositories.UserCustomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class UserCustomService {

    //Read et Delete User
    private final UserCustomRepository userCustomRepository;
    private final UserCustomMapper userCustomMapper;

    //Get List of User
    public List<UserCustomResponseDto> getAllUserCustom() {
        log.info("Listes des Utilisateurs récupérés");
        return userCustomRepository.findAll()
                .stream()
                .map(userCustomMapper::toResponseDto)
                .toList();
    }

    //Get User By Id
    public UserCustomResponseDto getUserCustomById(Long id) {
        log.info("Utilisateur récupéré avec le numéro : " + id);
        return userCustomRepository.findById(id)
                .map(userCustomMapper::toResponseDto)
                .orElseThrow(()->
                        new ResourceNotFoundException("L'utilisateur n'existe pas"));
    }

    //Delete User By Id
    public void deleteUserCustomById(Long id) {
        log.info("Utilisateur supprimé");
        UserCustom user = userCustomRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("L'utilisateur a supprimé n'existe pas"));
        userCustomRepository.delete(user);
    }
}
