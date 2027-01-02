package com.dam.cinema.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reservationId;

    @OneToOne
    @JoinColumn(name = "userCustomId")
    private UserCustom userCustomId;


    private int numberPlace;

    @ManyToOne
    @JoinColumn(name = "sessionId")
    private Session session;

}
