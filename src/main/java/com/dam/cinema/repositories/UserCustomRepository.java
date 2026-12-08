package com.dam.cinema.repositories;

import com.dam.cinema.entities.UserCustom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserCustomRepository extends JpaRepository<UserCustom, Long> {
    UserCustom findByEmail(String email);
}
