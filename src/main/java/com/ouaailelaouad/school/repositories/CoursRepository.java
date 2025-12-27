package com.ouaailelaouad.school.repositories;

import com.ouaailelaouad.school.entities.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {
    Cours findByCode(String code);
}