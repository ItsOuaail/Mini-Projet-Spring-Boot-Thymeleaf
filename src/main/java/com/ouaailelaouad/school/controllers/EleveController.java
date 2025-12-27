package com.ouaailelaouad.school.controllers;

import com.ouaailelaouad.school.entities.Eleve;
import com.ouaailelaouad.school.entities.Cours;
import com.ouaailelaouad.school.services.EleveService;
import com.ouaailelaouad.school.services.FiliereService;
import com.ouaailelaouad.school.services.CoursService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ArrayList;

@Controller
@RequestMapping("/eleves")
public class EleveController {

    @Autowired
    private EleveService eleveService;

    @Autowired
    private FiliereService filiereService;

    @Autowired
    private CoursService coursService;

    // Afficher la liste des élèves
    @GetMapping
    public String listEleves(Model model) {
        model.addAttribute("eleves", eleveService.getAll());
        return "eleves/list";
    }

    // Afficher le formulaire d'ajout
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereService.getAll());
        model.addAttribute("coursList", coursService.getAll());
        return "eleves/add";
    }

    // Enregistrer un nouvel élève
    @PostMapping("/add")
    public String addEleve(@ModelAttribute Eleve eleve,
                           @RequestParam(required = false) Long filiereId,
                           @RequestParam(required = false) List<Long> coursIds) {
        // Affecter la filière
        if (filiereId != null) {
            eleve.setFiliere(filiereService.getById(filiereId));
        }

        // Affecter les cours
        if (coursIds != null && !coursIds.isEmpty()) {
            List<Cours> coursList = new ArrayList<>();
            for (Long coursId : coursIds) {
                Cours cours = coursService.getById(coursId);
                if (cours != null) {
                    coursList.add(cours);
                }
            }
            eleve.setCours(coursList);
        }

        // Sauvegarder (le dossier administratif sera créé automatiquement)
        eleveService.save(eleve);
        return "redirect:/eleves";
    }

    // Afficher le formulaire de modification
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Eleve eleve = eleveService.getById(id);
        if (eleve == null) {
            return "redirect:/eleves";
        }
        model.addAttribute("eleve", eleve);
        model.addAttribute("filieres", filiereService.getAll());
        model.addAttribute("coursList", coursService.getAll());
        return "eleves/edit";
    }

    // Mettre à jour un élève
    @PostMapping("/update")
    public String updateEleve(@ModelAttribute Eleve eleve,
                              @RequestParam(required = false) Long filiereId,
                              @RequestParam(required = false) List<Long> coursIds) {
        // Récupérer l'élève existant
        Eleve existingEleve = eleveService.getById(eleve.getId());
        if (existingEleve == null) {
            return "redirect:/eleves";
        }

        // Mettre à jour les informations
        existingEleve.setNom(eleve.getNom());
        existingEleve.setPrenom(eleve.getPrenom());

        // Mettre à jour la filière
        if (filiereId != null) {
            existingEleve.setFiliere(filiereService.getById(filiereId));
        }

        // Mettre à jour les cours
        if (coursIds != null) {
            List<Cours> coursList = new ArrayList<>();
            for (Long coursId : coursIds) {
                Cours cours = coursService.getById(coursId);
                if (cours != null) {
                    coursList.add(cours);
                }
            }
            existingEleve.setCours(coursList);
        } else {
            existingEleve.setCours(new ArrayList<>());
        }

        eleveService.save(existingEleve);
        return "redirect:/eleves";
    }

    // Supprimer un élève
    @GetMapping("/delete/{id}")
    public String deleteEleve(@PathVariable Long id) {
        eleveService.delete(id);
        return "redirect:/eleves";
    }

    // Afficher les détails d'un élève
    @GetMapping("/details/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Eleve eleve = eleveService.getById(id);
        if (eleve == null) {
            return "redirect:/eleves";
        }
        model.addAttribute("eleve", eleve);
        return "eleves/details";
    }
}