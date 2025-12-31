package org.ayoub.miniprojet_springboot_thymeleaf.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Filiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idFiliere;
    private String nom;
    private String code;

    public String getNom() { return nom;}
    public void setNom(String nom) {this.nom = nom;}

    public int getIdFiliere() {return idFiliere;}
    public void setIdFiliere(int idFiliere) {this.idFiliere = idFiliere;}

    public String getCode() {return code;}
    public void setCode(String code) {this.code = code;}

    @OneToMany(mappedBy = "filiere", fetch = FetchType.LAZY)
    @JsonIgnoreProperties("filiere")
    private List<Cours> cours;

    @OneToMany(mappedBy = "filiere", fetch = FetchType.LAZY)
    @JsonIgnoreProperties("filiere")
    private List<Eleve> eleves;

    public List<Cours> getCours() {
        return cours;
    }

    public void setCours(List<Cours> cours) {
        this.cours = cours;
    }

    public List<Eleve> getEleves() {
        return eleves;
    }

    public void setEleves(List<Eleve> eleves) {
        this.eleves = eleves;
    }
}
