package com.ouaailelaouad.school.repositories;

import com.ouaailelaouad.school.entities.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FiliereRepository extends JpaRepository<Filiere, Long> {
    // Méthode personnalisée pour trouver par code
    Filiere findByCode(String code);
}