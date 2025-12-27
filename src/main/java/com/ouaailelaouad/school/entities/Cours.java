package com.ouaailelaouad.school.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Cours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code;

    @Column(nullable = false)
    private String intitule;

    // Un cours appartient à une filière
    @ManyToOne
    @JoinColumn(name = "filiere_id")
    private Filiere filiere;

    // Un cours peut être suivi par plusieurs élèves
    @ManyToMany(mappedBy = "cours")
    private List<Eleve> eleves = new ArrayList<>();

    // Constructeurs
    public Cours() {}

    public Cours(String code, String intitule) {
        this.code = code;
        this.intitule = intitule;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getIntitule() { return intitule; }
    public void setIntitule(String intitule) { this.intitule = intitule; }

    public Filiere getFiliere() { return filiere; }
    public void setFiliere(Filiere filiere) { this.filiere = filiere; }

    public List<Eleve> getEleves() { return eleves; }
    public void setEleves(List<Eleve> eleves) { this.eleves = eleves; }
}