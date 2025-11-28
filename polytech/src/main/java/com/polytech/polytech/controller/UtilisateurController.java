package com.capgemi.boitelivres.controller;

import com.capgemi.boitelivres.dto.UtilisateursRequestDto;
import com.capgemi.boitelivres.dto.UtilisateursResponseDto;
import com.capgemi.boitelivres.entity.Utilisateur;
import com.capgemi.boitelivres.mapper.Utilisateursmapper;
import com.capgemi.boitelivres.service.UtilisateurService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/utilisateurs")
public class UtilisateurController {
    public UtilisateurService utilisateurService;
    @Autowired
    public UtilisateurController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }
    @GetMapping("/{id}")
    public ResponseEntity<UtilisateursResponseDto> getutilisateur(@PathVariable Long id){

        UtilisateursResponseDto myuser= utilisateurService.getutilisateurparId(id);
        return ResponseEntity.ok(myuser);
    }
    @GetMapping
    public ResponseEntity<List<UtilisateursResponseDto>> getutilisateurs(){
        List<UtilisateursResponseDto> utilisateurs =  utilisateurService.getallutilisateurs();
        return ResponseEntity.ok(utilisateurs);
    }
    @PostMapping
    public ResponseEntity<UtilisateursResponseDto> createutilisateur(@Valid @RequestBody UtilisateursRequestDto utilisateursRequestDto){

        UtilisateursResponseDto user = utilisateurService.createuser(utilisateursRequestDto);
        return ResponseEntity.ok(user);
    }
    @PutMapping("/{id}")
    public ResponseEntity<UtilisateursResponseDto> modifierutilisateur(@PathVariable Long id , @Valid @RequestBody UtilisateursRequestDto requestDto){
        UtilisateursResponseDto user = utilisateurService.updateuser(id, requestDto);
        return ResponseEntity.ok(user);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUtilisateur(@PathVariable Long id) {
        utilisateurService.deleteUtilisateur(id);
        return ResponseEntity.noContent().build();
    }

}

