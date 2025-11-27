package com.example.myentreprise.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Departement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idDepartement;

    private String nomDepartement;
    private String descriptionDepartement;

    @OneToMany(mappedBy = "departement")
    private List<Employe> employes;
}
