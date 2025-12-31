package org.ayoub.miniprojet_springboot_thymeleaf.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;


@Entity
public class Eleve {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;
    private String prenom;

    public String getNom() { return nom;}
    public void setNom(String nom) {this.nom = nom;}
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getPrenom() {return prenom;}
    public void setPrenom(String prenom) {this.prenom = prenom;}

    @OneToOne(cascade = CascadeType.ALL)  //Le CascadeType.ALL est important ici car le dossier doit être créé automatiquement en même temps que l'élève.
    @JsonIgnoreProperties("eleve")
    private DossierAdministratif dossier;

    @ManyToOne  
    @JsonIgnoreProperties("eleve")
    private Filiere filiere;

    @ManyToMany(fetch = FetchType.EAGER)
    @JsonIgnoreProperties("eleve")
    private List<Cours> cours;

    public DossierAdministratif getDossier() {
        return dossier;
    }

    public void setDossier(DossierAdministratif dossier) {
        this.dossier = dossier;
    }

    public List<Cours> getCours() {
        return cours;
    }

    public void setCours(List<Cours> cours) {
        this.cours = cours;
    }

    public Filiere getFiliere() {
        return filiere;
    }

    public void setFiliere(Filiere filiere) {
        this.filiere = filiere;
    }
}
