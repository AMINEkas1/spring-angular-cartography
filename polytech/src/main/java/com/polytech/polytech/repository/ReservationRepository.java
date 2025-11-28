package com.capgemi.boitelivres.repository;

import com.capgemi.boitelivres.entity.Reservation;
import com.capgemi.boitelivres.entity.ReservationId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, ReservationId> {

}
