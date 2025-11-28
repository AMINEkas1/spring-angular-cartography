package com.capgemi.boitelivres.controller;

import com.capgemi.boitelivres.dto.ReservationRequestDto;
import com.capgemi.boitelivres.dto.ReservationResponseDto;
import com.capgemi.boitelivres.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {
    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }
    @GetMapping
    public List<ReservationResponseDto> getAllReservations() {
        return reservationService.getallReservations();
    }
    @PostMapping
    public ReservationResponseDto createReservation(@RequestBody ReservationRequestDto dto) {
        return reservationService.createReservation(dto);
    }

}

