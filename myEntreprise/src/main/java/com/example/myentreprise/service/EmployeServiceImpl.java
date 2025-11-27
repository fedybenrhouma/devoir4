package com.example.myentreprise.service;

import com.example.myentreprise.entities.Employe;
import com.example.myentreprise.entities.Departement;
import com.example.myentreprise.repos.EmployeRepository;
import com.example.myentreprise.repos.DepartementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeServiceImpl implements EmployeService {
    @Autowired
    EmployeRepository employeRepository;

    @Autowired
    DepartementRepository departementRepository;

    @Override
    public Employe saveEmploye(Employe e) {
        if (e.getDepartement() != null && e.getDepartement().getIdDepartement() != 0) {
            Departement departement = departementRepository.findById(e.getDepartement().getIdDepartement())
                    .orElseThrow(() -> new RuntimeException("Departement introuvable"));
            e.setDepartement(departement);
        }
        return employeRepository.save(e);
    }

    @Override
    public Employe updateEmploye(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public void deleteEmploye(Employe e) {
        employeRepository.delete(e);
    }

    @Override
    public void deleteEmployeById(Long id) {
        employeRepository.deleteById(id);
    }

    @Override
    public Employe getEmploye(Long id) {
        return employeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Employe> getAllEmployes() {
        return employeRepository.findAll();
    }

    @Override
    public List<Employe> findByNomEmploye(String nom) {
        return employeRepository.findByNomEmploye(nom);
    }

    @Override
    public List<Employe> findByNomEmployeContains(String nom) {
        return employeRepository.findByNomEmployeContains(nom);
    }

    @Override
    public List<Employe> findByNomPoste(String nom, String poste) {
        return employeRepository.findByNomEmploye(nom);
    }

    @Override
    public List<Employe> findByDepartement(Departement departement) {
        return employeRepository.findByDepartement(departement);
    }

    @Override
    public List<Employe> findByDepartementIdDepartement(Long id) {
        return employeRepository.findByDepartementIdDepartement(id);
    }

    @Override
    public List<Employe> findByOrderByNomEmployeAsc() {
        return employeRepository.findByOrderByNomEmployeAsc();
    }

    @Override
    public List<Employe> trierEmployesNomsSalaire() {
        return employeRepository.trierEmployesNomsSalaire();
    }
}
