package org.ayoub.miniprojet_springboot_thymeleaf.controllers;

import org.ayoub.miniprojet_springboot_thymeleaf.entities.Eleve;
import org.ayoub.miniprojet_springboot_thymeleaf.repositories.FiliereRepository;
import org.ayoub.miniprojet_springboot_thymeleaf.services.imp.impEleve;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/eleves")
public class EleveController {

    @Autowired
    private impEleve service;

    @Autowired
    private FiliereRepository filiereRepository;

    @GetMapping("/liste")
    public String getAll(Model model) {
        model.addAttribute("eleves", service.getEleves());
        return "eleves/liste";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereRepository.findAll());
        return "eleves/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("eleve") Eleve eleve) {
        // Si l'ID est 0 ou null, c'est un nouvel élève
        if (eleve.getId() == 0) {
            service.addEleve(eleve);
        } else {
            service.updateEleve(eleve);
        }
        return "redirect:/eleves/liste";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Eleve eleve = service.getEleveById(id);
        if (eleve != null) {
            model.addAttribute("eleve", eleve);
            model.addAttribute("filieres", filiereRepository.findAll());
            return "eleves/form"; // Utilise le même formulaire que l'ajout
        }
        return "redirect:/eleves/liste";
    }

    @GetMapping("/details/{id}")
    public String getDetails(@PathVariable int id, Model model) {
        Eleve eleve = service.getEleveById(id);
        model.addAttribute("eleve", eleve);
        return "eleves/details";
    }

    @GetMapping("/delete/{id}")
    public String deleteById(@PathVariable int id) {
        service.deleteEleve(id);
        return "redirect:/eleves/liste";
    }
}