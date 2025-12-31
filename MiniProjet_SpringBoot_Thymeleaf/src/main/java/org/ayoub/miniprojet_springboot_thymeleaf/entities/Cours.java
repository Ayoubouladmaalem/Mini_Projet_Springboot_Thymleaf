package org.ayoub.miniprojet_springboot_thymeleaf.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
public class Cours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCours;
    private String intitule;
    private String code;

    public String getIntitule() { return intitule;}
    public void setIntitule(String intitule) {this.intitule = intitule;}

    public int getIdCours() {return idCours;}
    public void setIdCours(int idCours) {this.idCours = idCours;}

    public String getCode() {return code;}
    public void setCode(String code) {this.code = code;}

    public Filiere getFiliere() {
        return filiere;
    }

    public void setFiliere(Filiere filiere) {
        this.filiere = filiere;
    }

    @ManyToOne
    @JsonIgnoreProperties("cours")
    private Filiere filiere;

}
