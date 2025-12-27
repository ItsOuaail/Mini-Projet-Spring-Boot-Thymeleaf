package com.ouaailelaouad.school.controllers;

import com.ouaailelaouad.school.entities.Filiere;
import com.ouaailelaouad.school.services.FiliereService;
import com.ouaailelaouad.school.services.EleveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    @Autowired
    private FiliereService filiereService;

    @Autowired
    private EleveService eleveService;

    // Afficher la liste des filières
    @GetMapping
    public String listFilieres(Model model) {
        model.addAttribute("filieres", filiereService.getAll());
        return "filieres/list";
    }

    // Afficher le formulaire d'ajout
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("filiere", new Filiere());
        return "filieres/add";
    }

    // Enregistrer une nouvelle filière
    @PostMapping("/add")
    public String addFiliere(@ModelAttribute Filiere filiere) {
        filiereService.save(filiere);
        return "redirect:/filieres";
    }

    // Afficher le formulaire de modification
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Filiere filiere = filiereService.getById(id);
        if (filiere == null) {
            return "redirect:/filieres";
        }
        model.addAttribute("filiere", filiere);
        return "filieres/edit";
    }

    // Mettre à jour une filière
    @PostMapping("/update")
    public String updateFiliere(@ModelAttribute Filiere filiere) {
        filiereService.save(filiere);
        return "redirect:/filieres";
    }

    // Supprimer une filière
    @GetMapping("/delete/{id}")
    public String deleteFiliere(@PathVariable Long id) {
        filiereService.delete(id);
        return "redirect:/filieres";
    }

    // Afficher les détails d'une filière (élèves + cours)
    @GetMapping("/details/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Filiere filiere = filiereService.getById(id);
        if (filiere == null) {
            return "redirect:/filieres";
        }
        model.addAttribute("filiere", filiere);
        model.addAttribute("eleves", filiere.getEleves());
        model.addAttribute("cours", filiere.getCours());
        return "filieres/details";
    }
}