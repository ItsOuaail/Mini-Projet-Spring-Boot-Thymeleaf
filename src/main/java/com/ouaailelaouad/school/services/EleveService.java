package com.ouaailelaouad.school.services;

import com.ouaailelaouad.school.entities.Eleve;
import com.ouaailelaouad.school.entities.DossierAdministratif;
import com.ouaailelaouad.school.repositories.EleveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Year;
import java.util.List;

@Service
public class EleveService {

    @Autowired
    private EleveRepository eleveRepository;

    public List<Eleve> getAll() {
        return eleveRepository.findAll();
    }

    public Eleve getById(Long id) {
        return eleveRepository.findById(id).orElse(null);
    }

    @Transactional
    public Eleve save(Eleve eleve) {
        // Créer le dossier administratif s'il n'existe pas
        if (eleve.getDossierAdministratif() == null) {
            DossierAdministratif dossier = new DossierAdministratif();

            // Générer un numéro temporaire
            String filiereCode = eleve.getFiliere() != null ?
                    eleve.getFiliere().getCode() : "NONE";
            String annee = String.valueOf(Year.now().getValue());
            String numeroTemporaire = filiereCode + "-" + annee + "-TEMP";

            dossier.setNumeroInscription(numeroTemporaire);
            eleve.setDossierAdministratif(dossier);
            dossier.setEleve(eleve);
        }

        // Première sauvegarde pour obtenir l'ID
        Eleve savedEleve = eleveRepository.save(eleve);

        // Mettre à jour le numéro d'inscription avec l'ID réel
        String filiereCode = savedEleve.getFiliere() != null ?
                savedEleve.getFiliere().getCode() : "NONE";
        String annee = String.valueOf(Year.now().getValue());
        String numeroFinal = filiereCode + "-" + annee + "-" + savedEleve.getId();

        savedEleve.getDossierAdministratif().setNumeroInscription(numeroFinal);

        // Deuxième sauvegarde pour mettre à jour le numéro
        return eleveRepository.save(savedEleve);
    }

    public void delete(Long id) {
        eleveRepository.deleteById(id);
    }

    public List<Eleve> getByFiliere(Long filiereId) {
        return eleveRepository.findByFiliereId(filiereId);
    }
}