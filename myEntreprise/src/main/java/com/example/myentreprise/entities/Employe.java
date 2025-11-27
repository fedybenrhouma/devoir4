package com.example.myentreprise.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Employe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idEmploye;

    private String nomEmploye;
    private String poste;
    private Date dateEmbauche;
    private String salaire;
    @ManyToOne
    @JoinColumn(name = "id_departement")
    @JsonIgnoreProperties("employes")
    private Departement departement;

    public Employe() {
        super();
    }

    public Employe(String salaire, Date dateEmbauche, String poste, String nomEmploye) {
        this.salaire = salaire;
        this.dateEmbauche = dateEmbauche;
        this.poste = poste;
        this.nomEmploye = nomEmploye;
    }

    public long getIdEmploye() {
        return idEmploye;
    }

    public void setIdEmploye(long idEmploye) {
        this.idEmploye = idEmploye;
    }

    public String getNomEmploye() {
        return nomEmploye;
    }

    public void setNomEmploye(String nomEmploye) {
        this.nomEmploye = nomEmploye;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public Date getDateEmbauche() {
        return dateEmbauche;
    }

    public void setDateEmbauche(Date dateEmbauche) {
        this.dateEmbauche = dateEmbauche;
    }

    public String getSalaire() {
        return salaire;
    }

    public void setSalaire(String salaire) {
        this.salaire = salaire;
    }


    @Override
    public String toString() {
        return "Employe{" +
                "idEmploye=" + idEmploye +
                ", nomEmploye='" + nomEmploye + '\'' +
                ", poste='" + poste + '\'' +
                ", dateEmbauche=" + dateEmbauche +
                ", salaire='" + salaire + '\'' +
                '}';
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }
}
