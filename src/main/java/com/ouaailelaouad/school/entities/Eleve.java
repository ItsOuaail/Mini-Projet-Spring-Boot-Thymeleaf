package com.ouaailelaouad.school.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Eleve {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    // Un élève appartient à une filière
    @ManyToOne
    @JoinColumn(name = "filiere_id")
    private Filiere filiere;

    // Un élève a un dossier administratif
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "dossier_id", unique = true)
    private DossierAdministratif dossierAdministratif;

    // Un élève peut suivre plusieurs cours
    @ManyToMany
    @JoinTable(
            name = "eleve_cours",
            joinColumns = @JoinColumn(name = "eleve_id"),
            inverseJoinColumns = @JoinColumn(name = "cours_id")
    )
    private List<Cours> cours = new ArrayList<>();

    // Constructeurs
    public Eleve() {}

    public Eleve(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public Filiere getFiliere() { return filiere; }
    public void setFiliere(Filiere filiere) { this.filiere = filiere; }

    public DossierAdministratif getDossierAdministratif() {
        return dossierAdministratif;
    }
    public void setDossierAdministratif(DossierAdministratif dossier) {
        this.dossierAdministratif = dossier;
    }

    public List<Cours> getCours() { return cours; }
    public void setCours(List<Cours> cours) { this.cours = cours; }
}