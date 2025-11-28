package com.capgemi.boitelivres.service;

import com.capgemi.boitelivres.dto.ReservationRequestDto;
import com.capgemi.boitelivres.dto.ReservationResponseDto;
import com.capgemi.boitelivres.entity.Boite;
import com.capgemi.boitelivres.entity.Reservation;
import com.capgemi.boitelivres.entity.Utilisateur;
import com.capgemi.boitelivres.exception.BoiteInexistanteException;
import com.capgemi.boitelivres.exception.ReservationInexistanteException;
import com.capgemi.boitelivres.exception.UtilisateurInexistantException;
import com.capgemi.boitelivres.mapper.ReservationMapper;
import com.capgemi.boitelivres.repository.BoiteRepository;
import com.capgemi.boitelivres.repository.ReservationRepository;
import com.capgemi.boitelivres.repository.Utilisateursrepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationService {

    public  ReservationRepository reservationRepository;
    public  Utilisateursrepository utilisateursrepository;
    public  BoiteRepository boiteRepository;
    public ReservationService(ReservationRepository repo1,Utilisateursrepository repo2,BoiteRepository repo3){
        this.reservationRepository=repo1;
        this.utilisateursrepository=repo2;
        this.boiteRepository=repo3;
    }
    public List<ReservationResponseDto> getallReservations() {
        List<Reservation> reservations = reservationRepository.findAll();
        List<ReservationResponseDto> response=reservations.stream().map(ReservationMapper::toDTO).collect(Collectors.toList());
        return response;
    }

    public ReservationResponseDto createReservation(ReservationRequestDto reservationRequestDto) {
        Utilisateur utilisateur = utilisateursrepository.findById(reservationRequestDto.getUtilisateurId()).orElseThrow(()->new UtilisateurInexistantException("Utilisateur inexistant"));
        Boite boite= boiteRepository.findById(reservationRequestDto.getBoiteId()).orElseThrow(()->new BoiteInexistanteException("Boite inexistante"));
        Reservation notre_reservation = ReservationMapper.toEntity(reservationRequestDto,utilisateur,boite);
        reservationRepository.save(notre_reservation);
        return  ReservationMapper.toDTO(notre_reservation);
    }



}
