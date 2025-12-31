package org.ayoub.miniprojet_springboot_thymeleaf.services.imp;

import org.ayoub.miniprojet_springboot_thymeleaf.entities.DossierAdministratif;
import org.ayoub.miniprojet_springboot_thymeleaf.entities.Eleve;
import org.ayoub.miniprojet_springboot_thymeleaf.repositories.EleveRepository;
import org.ayoub.miniprojet_springboot_thymeleaf.repositories.FiliereRepository;
import org.ayoub.miniprojet_springboot_thymeleaf.services.serviceEleve;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
@Service
public class impEleve implements serviceEleve {

    @Autowired
    EleveRepository repository;

    @Override
    public List<Eleve> getEleves() {
        return repository.findAll();
    }

    @Override
    public void addEleve(Eleve eleve) {
        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setDateCreation(LocalDate.now());

        eleve.setDossier(dossier);

        Eleve savedEleve = repository.save(eleve);

        String codeFiliere = (savedEleve.getFiliere() != null) ? savedEleve.getFiliere().getCode() : "SANS";
        String numeroInscription = codeFiliere + "-" + LocalDate.now().getYear() + "-" + savedEleve.getId();

        savedEleve.getDossier().setNumeroInscription(numeroInscription);
        repository.save(savedEleve);
    }

    @Override
    public Eleve getEleveById(int id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void updateEleve(Eleve eleve) {
        Eleve existingEleve = repository.findById(eleve.getId()).orElse(null);
        if (existingEleve != null) {
            existingEleve.setNom(eleve.getNom());
            existingEleve.setPrenom(eleve.getPrenom());
            existingEleve.setFiliere(eleve.getFiliere());
            repository.save(existingEleve);
        }
    }

    @Override
    public void deleteEleve(int id) {
        repository.deleteById(id);
    }
}