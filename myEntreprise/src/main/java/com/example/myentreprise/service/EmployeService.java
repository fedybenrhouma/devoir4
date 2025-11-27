package com.example.myentreprise.service;

import com.example.myentreprise.entities.Employe;
import com.example.myentreprise.entities.Departement;

import java.util.List;

public interface EmployeService {
    Employe saveEmploye(Employe e);
    Employe updateEmploye(Employe e);
    void deleteEmploye(Employe e);
    void deleteEmployeById(Long id);
    Employe getEmploye(Long id);
    List<Employe> getAllEmployes();
    List<Employe> findByNomEmploye(String nom);
    List<Employe> findByNomEmployeContains(String nom);
    List<Employe> findByNomPoste(String nom, String poste);
    List<Employe> findByDepartement(Departement departement);
    List<Employe> findByDepartementIdDepartement(Long id);
    List<Employe> findByOrderByNomEmployeAsc();
    List<Employe> trierEmployesNomsSalaire();
}
