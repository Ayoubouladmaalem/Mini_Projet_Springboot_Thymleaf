package org.ayoub.miniprojet_springboot_thymeleaf.controllers;

import org.ayoub.miniprojet_springboot_thymeleaf.entities.Filiere;
import org.ayoub.miniprojet_springboot_thymeleaf.services.serviceFiliere;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    @Autowired
    private serviceFiliere service;

    @GetMapping
    public String listFilieres(Model model) {
        model.addAttribute("filieres", service.getFilieres());
        return "filieres/liste";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("filiere", new Filiere());
        return "filieres/form";
    }

    @PostMapping("/save")
    public String saveFiliere(@ModelAttribute("filiere") Filiere filiere) {
        service.addFiliere(filiere);
        return "redirect:/filieres";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("filiere", service.getFiliereById(id));
        return "filieres/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteFiliere(@PathVariable int id) {
        service.deleteFiliere(id);
        return "redirect:/filieres";
    }

    @GetMapping("/details/{id}")
    public String showDetails(@PathVariable int id, Model model) {
        Filiere f = service.getFiliereById(id);
        model.addAttribute("filiere", f);
        model.addAttribute("eleves", f.getEleves()); // Relation @OneToMany
        model.addAttribute("cours", f.getCours());   // Relation @OneToMany
        return "filieres/details";
    }
}