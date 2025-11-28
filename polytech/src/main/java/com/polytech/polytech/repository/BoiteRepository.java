package com.capgemi.boitelivres.repository;

import com.capgemi.boitelivres.entity.Boite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoiteRepository extends JpaRepository<Boite,Long> {
}
