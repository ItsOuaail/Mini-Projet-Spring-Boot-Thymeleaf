package com.ouaailelaouad.school.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class DossierAdministratif {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String numeroInscription;

    @Column(nullable = false)
    private LocalDate dateCreation;

    // Un dossier appartient à un seul élève
    @OneToOne(mappedBy = "dossierAdministratif")
    private Eleve eleve;

    // Constructeurs
    public DossierAdministratif() {
        this.dateCreation = LocalDate.now();
    }

    public DossierAdministratif(String numeroInscription) {
        this.numeroInscription = numeroInscription;
        this.dateCreation = LocalDate.now();
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNumeroInscription() { return numeroInscription; }
    public void setNumeroInscription(String numeroInscription) {
        this.numeroInscription = numeroInscription;
    }

    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Eleve getEleve() { return eleve; }
    public void setEleve(Eleve eleve) { this.eleve = eleve; }
}