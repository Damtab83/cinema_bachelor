package com.dam.cinema.services;

import com.dam.cinema.dtos.requests.RegisterRequestDto;
import com.dam.cinema.entities.UserCustom;
import com.dam.cinema.repositories.UserCustomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class RegistrationLoginService {

    //Create User in Register function
    private final UserCustomRepository userCustomRepository;

    public ResponseEntity<?> regiterUserCustom(RegisterRequestDto requestDto) {
        if(userCustomRepository.findByEmail(requestDto.email()) != null) {
            return ResponseEntity.badRequest().body("L'utilisateur existe déjà");
        }

        UserCustom user = new UserCustom();
        user.setFirstname(requestDto.firstname());
        user.setLastname(requestDto.lastname());
        user.setEmail(requestDto.email());
        user.setPassword(requestDto.password());

        userCustomRepository.save(user);
        log.info("Utilisateur créé");
        return ResponseEntity.ok("Utilisateur enregistré");
    }
}
