package org.ayoub.miniprojet_springboot_thymeleaf.controllers;

import org.ayoub.miniprojet_springboot_thymeleaf.entities.Cours;
import org.ayoub.miniprojet_springboot_thymeleaf.entities.Filiere;
import org.ayoub.miniprojet_springboot_thymeleaf.services.imp.impCours;
import org.ayoub.miniprojet_springboot_thymeleaf.services.serviceFiliere;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cours")
public class CoursController {


    @Autowired
    private impCours service;

    @Autowired
    private serviceFiliere filiereService;

    @GetMapping
    public String listCours(Model model) {
        model.addAttribute("listeCours", service.getCours());
        return "cours/liste";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        Cours cours = new Cours();
        cours.setFiliere(new Filiere());

        model.addAttribute("cours", cours);
        model.addAttribute("filieres", filiereService.getFilieres());
        return "cours/form";
    }


    @PostMapping("/save")
    public String saveCours(@ModelAttribute("cours") Cours cours) {
        service.addCours(cours);
        return "redirect:/cours";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("cours", service.getCoursById(id));
        model.addAttribute("filieres", filiereService.getFilieres());
        return "cours/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteCours(@PathVariable int id) {
        service.deleteCours(id);
        return "redirect:/cours";
    }
}