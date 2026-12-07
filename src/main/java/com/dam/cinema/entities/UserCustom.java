package com.dam.cinema.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class UserCustom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userCustomId;
    private String firstname;
    private String lastname;

    @Email
    private String email;
    private String password;

    @Enumerated(value = EnumType.STRING)
    private Role role;

}
