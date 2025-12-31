package org.ayoub.miniprojet_springboot_thymeleaf.services;

import org.ayoub.miniprojet_springboot_thymeleaf.entities.Cours;

import java.util.List;

public interface serviceCours {
    List<Cours> getCours();
    void addCours(Cours cours);
    Cours getCoursById(int id);
    void updateCours(Cours cours);
    void deleteCours(int id);
}
