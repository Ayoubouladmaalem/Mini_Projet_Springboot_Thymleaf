package org.ayoub.miniprojet_springboot_thymeleaf.services.imp;

import org.ayoub.miniprojet_springboot_thymeleaf.entities.Filiere;
import org.ayoub.miniprojet_springboot_thymeleaf.repositories.FiliereRepository;
import org.ayoub.miniprojet_springboot_thymeleaf.services.serviceFiliere;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class impFiliere implements serviceFiliere {

    @Autowired
    FiliereRepository repository;

    @Override
    public List<Filiere> getFilieres() {
        return repository.findAll();
    }

    @Override
    public void addFiliere(Filiere filiere) {
         repository.save(filiere);
    }

    @Override
    public Filiere getFiliereById(int id) {
        return repository.findById(id).get();
    }

    @Override
    public void updateFiliere(Filiere filiere) {
        Filiere searchfiliere = getFiliereById(filiere.getIdFiliere());
        if (searchfiliere != null) {
            searchfiliere.setNom(filiere.getNom());
            searchfiliere.setCode(filiere.getCode());
            repository.save(searchfiliere);
        }
        repository.save(filiere);
    }

    @Override
    public void deleteFiliere(int id) {
        repository.deleteById(id);
    }
}
