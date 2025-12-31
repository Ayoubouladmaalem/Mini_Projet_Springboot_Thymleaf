package org.ayoub.miniprojet_springboot_thymeleaf.services;

import org.ayoub.miniprojet_springboot_thymeleaf.entities.Eleve;

import java.util.List;

public interface serviceEleve {
    List<Eleve> getEleves();
    void addEleve(Eleve eleve);
    Eleve getEleveById(int id);
    void updateEleve(Eleve eleve);
    void deleteEleve(int id);
}
