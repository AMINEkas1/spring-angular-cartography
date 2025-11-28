package com.capgemi.boitelivres.service;

import com.capgemi.boitelivres.dto.BoiteRequestDto;
import com.capgemi.boitelivres.dto.BoiteResponseDto;
import com.capgemi.boitelivres.entity.Boite;
import com.capgemi.boitelivres.mapper.BoiteMapper;
import com.capgemi.boitelivres.repository.BoiteRepository;
import com.capgemi.boitelivres.exception.BoiteInexistanteException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import com.capgemi.boitelivres.entity.Coordonnees;

import com.capgemi.boitelivres.exception.CoordonneesInexistantesException;
import com.capgemi.boitelivres.repository.CoordonneesRepository;
@Service
public class BoiteService {
    private final  CoordonneesRepository coordonneesRepo;

    private final BoiteRepository boiteRepo;

    public BoiteService(BoiteRepository boiteRepo, CoordonneesRepository coordonneesRepo) {

        this.coordonneesRepo=coordonneesRepo;
        this.boiteRepo = boiteRepo;}

    public BoiteResponseDto getBoiteParId(Long id) {
        Boite boite = boiteRepo.findById(id)
                .orElseThrow(() -> new BoiteInexistanteException("Boite inexistante : " + id));
        Coordonnees coord = coordonneesRepo.findByBoites_Id(id)

                .orElseThrow(() -> new CoordonneesInexistantesException("Coordonnées introuvables pour la boîte : " + id));
        boite.setCoordonnees(coord);
        return BoiteMapper.toDTO(boite);
    }

    public List<BoiteResponseDto> getAllBoites() {
        return boiteRepo.findAll()
                .stream()
                .map(BoiteMapper::toDTO)
                .collect(Collectors.toList());
    }

    public BoiteResponseDto createBoite(BoiteRequestDto boiteRequestDto) {
        Boite boite = BoiteMapper.toEntity(boiteRequestDto);
        Boite savedBoite = boiteRepo.save(boite);
        return BoiteMapper.toDTO(savedBoite);
    }
    public BoiteResponseDto updateBoite(Long id, BoiteRequestDto boiteRequestDto) {
        Boite boite = boiteRepo.findById(id)
                .orElseThrow(() -> new BoiteInexistanteException("Boite inexistante : " + id));

        boite.setNom(boiteRequestDto.getNom());
        boite.setQuantite(boiteRequestDto.getQuantite());
        Boite updatedBoite = boiteRepo.save(boite);
        return BoiteMapper.toDTO(updatedBoite);
    }
    public void deleteBoite(Long id) {
        Boite boite = boiteRepo.findById(id)
                .orElseThrow(() -> new BoiteInexistanteException("Boite inexistante : " + id));
        boiteRepo.delete(boite);
    }
}
