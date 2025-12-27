package com.ouaailelaouad.school.controllers;

import com.ouaailelaouad.school.entities.Cours;
import com.ouaailelaouad.school.services.CoursService;
import com.ouaailelaouad.school.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cours")
public class CoursController {

    @Autowired
    private CoursService coursService;

    @Autowired
    private FiliereService filiereService;

    // Afficher la liste des cours
    @GetMapping
    public String listCours(Model model) {
        model.addAttribute("coursList", coursService.getAll());
        return "cours/list";
    }

    // Afficher le formulaire d'ajout
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("cours", new Cours());
        model.addAttribute("filieres", filiereService.getAll());
        return "cours/add";
    }

    // Enregistrer un nouveau cours
    @PostMapping("/add")
    public String addCours(@ModelAttribute Cours cours,
                           @RequestParam(required = false) Long filiereId) {
        if (filiereId != null) {
            cours.setFiliere(filiereService.getById(filiereId));
        }
        coursService.save(cours);
        return "redirect:/cours";
    }

    // Afficher le formulaire de modification
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Cours cours = coursService.getById(id);
        if (cours == null) {
            return "redirect:/cours";
        }
        model.addAttribute("cours", cours);
        model.addAttribute("filieres", filiereService.getAll());
        return "cours/edit";
    }

    // Mettre à jour un cours
    @PostMapping("/update")
    public String updateCours(@ModelAttribute Cours cours,
                              @RequestParam(required = false) Long filiereId) {
        if (filiereId != null) {
            cours.setFiliere(filiereService.getById(filiereId));
        }
        coursService.save(cours);
        return "redirect:/cours";
    }

    // Supprimer un cours
    @GetMapping("/delete/{id}")
    public String deleteCours(@PathVariable Long id) {
        coursService.delete(id);
        return "redirect:/cours";
    }
}