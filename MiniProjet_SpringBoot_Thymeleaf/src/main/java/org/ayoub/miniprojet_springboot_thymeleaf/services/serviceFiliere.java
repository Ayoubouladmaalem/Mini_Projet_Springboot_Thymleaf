package org.ayoub.miniprojet_springboot_thymeleaf.services;

import org.ayoub.miniprojet_springboot_thymeleaf.entities.Filiere;

import java.util.List;

public interface serviceFiliere {

    List<Filiere> getFilieres();
    void addFiliere(Filiere filiere);
    Filiere getFiliereById(int id);
    void updateFiliere(Filiere filiere);
    void deleteFiliere(int id);
}
