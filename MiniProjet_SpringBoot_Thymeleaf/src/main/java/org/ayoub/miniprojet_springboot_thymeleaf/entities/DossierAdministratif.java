package org.ayoub.miniprojet_springboot_thymeleaf.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDate;


@Entity
public class DossierAdministratif {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDossier;
    private String numeroInscription;
    private LocalDate dateCreation;

    public int getIdDossier() {return idDossier;}
    public void setIdDossier(int idDossier) {this.idDossier = idDossier;}

    public String getNumeroInscription() {return numeroInscription;}
    public void setNumeroInscription(String numeroInscription) {this.numeroInscription = numeroInscription;}

    public LocalDate getDateCreation() {return dateCreation;}
    public void setDateCreation(LocalDate dateCreation) {this.dateCreation = dateCreation;}

}
