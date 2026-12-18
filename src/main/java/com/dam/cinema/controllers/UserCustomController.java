package com.dam.cinema.controllers;

import com.dam.cinema.dtos.responses.UserCustomResponseDto;
import com.dam.cinema.services.UserCustomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/client")
@RequiredArgsConstructor
@Slf4j
public class UserCustomController {

    //Differents routing for UserCustom
    private UserCustomService userCustomService;

    //Get All UserCustom
    @GetMapping
    public ResponseEntity<List<UserCustomResponseDto>> getAllUserCustom() {
        List<UserCustomResponseDto> myUserCustomers = userCustomService.getAllUserCustom();
        log.info("Requête GET terminée : {} utilisateur(s) récupé(s)",
                myUserCustomers.size());
        return ResponseEntity.ok(myUserCustomers);
    }

    //Get UserCustom By Id
    @GetMapping("/{id}")
    public ResponseEntity<UserCustomResponseDto> getUserCustomById(@PathVariable Long id) {
        UserCustomResponseDto myUserCustom = userCustomService.getUserCustomById(id);
        if(myUserCustom == null) {
            return ResponseEntity.notFound().build();
        }
        log.info("Requête GET reçue : récupération de l'utilisateur ID={}", id);
        return ResponseEntity.ok(myUserCustom);
    }

    //Delete UserCustom
    @DeleteMapping("/{id}")
    public void deleteUserCustom(@PathVariable Long id) {
        userCustomService.deleteUserCustomById(id);
        log.info("Requête DELETE terminée : utilisateur ID={} supprimé", id);
    }
}
