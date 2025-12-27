package com.ouaailelaouad.school.repositories;

import com.ouaailelaouad.school.entities.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EleveRepository extends JpaRepository<Eleve, Long> {
    // Trouver tous les élèves d'une filière
    List<Eleve> findByFiliereId(Long filiereId);
}