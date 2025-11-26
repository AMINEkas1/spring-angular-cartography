package com.polytech.polytech.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "reservation")
@Data
public class Reservation {

    @EmbeddedId
    private ReservationId id;

    @ManyToOne
    @MapsId("utilisateurId") // Maps the utilisateurId field of ReservationId
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;

    @ManyToOne
    @MapsId("boiteId") // Maps the boiteId field of ReservationId
    @JoinColumn(name = "boite_id", nullable = false)
    private Boite boite;

    @Column(nullable = false)
    private Integer reservation;
}
