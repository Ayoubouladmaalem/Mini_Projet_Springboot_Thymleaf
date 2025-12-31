package org.ayoub.miniprojet_springboot_thymeleaf.services.imp;

import org.ayoub.miniprojet_springboot_thymeleaf.entities.Cours;
import org.ayoub.miniprojet_springboot_thymeleaf.entities.Filiere;
import org.ayoub.miniprojet_springboot_thymeleaf.repositories.CoursRepository;
import org.ayoub.miniprojet_springboot_thymeleaf.repositories.FiliereRepository;
import org.ayoub.miniprojet_springboot_thymeleaf.services.serviceCours;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class impCours implements serviceCours {

    @Autowired
    CoursRepository repository;
    @Autowired
    FiliereRepository filiereRepository;

    @Override
    public List<Cours> getCours() {
        return repository.findAll();
    }

    @Override
    public void addCours(Cours cours) {
        if (cours.getFiliere() != null && cours.getFiliere().getIdFiliere() > 0) {
            Filiere filiere = filiereRepository.findById(cours.getFiliere().getIdFiliere()).orElse(null);
            cours.setFiliere(filiere);
        }
        repository.save(cours);
    }

    @Override
    public Cours getCoursById(int id) {
        return repository.findById(id).get();
    }

    @Override
    public void updateCours(Cours cours) {
        Cours searchCours = getCoursById(cours.getIdCours());
        if (searchCours != null) {
            searchCours.setCode(cours.getCode());
            searchCours.setIntitule(cours.getIntitule());

            if (cours.getFiliere() != null) {
                Filiere filiere = filiereRepository.findById(cours.getFiliere().getIdFiliere()).get();
                searchCours.setFiliere(filiere);
            }
            repository.save(searchCours);

        }
        repository.save(cours);
    }

    @Override
    public void deleteCours(int id) {
        repository.deleteById(id);
    }
}
