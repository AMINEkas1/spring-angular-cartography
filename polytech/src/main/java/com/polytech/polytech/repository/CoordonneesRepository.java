package com.capgemi.boitelivres.repository;

import com.capgemi.boitelivres.entity.Coordonnees;
import com.capgemi.boitelivres.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface CoordonneesRepository extends JpaRepository<Coordonnees, Long> {
    Optional<Coordonnees> findByBoites_Id(Long boiteId);
}
