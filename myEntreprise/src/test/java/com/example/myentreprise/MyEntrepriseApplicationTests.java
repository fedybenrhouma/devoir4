package com.example.myentreprise;

import com.example.myentreprise.entities.Employe;
import com.example.myentreprise.entities.Departement;
import com.example.myentreprise.repos.EmployeRepository;
import com.example.myentreprise.repos.DepartementRepository;
import com.example.myentreprise.service.EmployeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.List;

@SpringBootTest
class EntrepriseApplicationTests {

    @Autowired
    private EmployeService employeService;

    @Autowired
    private EmployeRepository employeRepository;

    @Autowired
    private DepartementRepository departementRepository;

    @Test
    public void testCreateEmploye() {
        // Créer et sauvegarder un departement
        Departement departement = new Departement();
        departement.setNomDepartement("IT");
        departement.setDescriptionDepartement("Information Technology");
        departement = departementRepository.save(departement);

        //  Créer un employe lié à ce departement
        Employe employe = new Employe();
        employe.setNomEmploye("Dupont");
        employe.setPoste("Développeur");
        employe.setDateEmbauche(new Date());
        employe.setSalaire("45000");
        employe.setDepartement(departement);

        // Sauvegarder l'employe
        employeService.saveEmploye(employe);
        System.out.println("✅ Employe créé : " + employe.getNomEmploye() +
                " | Departement : " + employe.getDepartement().getNomDepartement());
    }

    @Test
    public void testFindEmploye() {
        Employe e = employeService.getEmploye(1L);
        System.out.println(e);
    }

    @Test
    public void testUpdateEmploye() {
        Employe e = employeService.getEmploye(1L);
        if (e != null) {
            e.setSalaire("50000");
            employeService.updateEmploye(e);
            System.out.println("Employe mis à jour : " + e);
        }
    }

    @Test
    public void testFindByNomEmployeContains() {
        List<Employe> employes = employeService.findByNomEmployeContains("D");
        for (Employe e : employes) {
            System.out.println(e);
        }
    }

    @Test
    public void testFindByDepartementId() {
        List<Employe> employes = employeService.findByDepartementIdDepartement(1L);
        for (Employe e : employes) {
            System.out.println(e);
        }
    }

    @Test
    public void testTrierEmployesNomsSalaire() {
        List<Employe> employes = employeService.trierEmployesNomsSalaire();
        for (Employe e : employes) {
            System.out.println(e);
        }
    }

    @Test
    public void testFindByNomEmploye() {
        List<Employe> employes = employeService.findByNomEmploye("Dupont");
        for (Employe e : employes) {
            System.out.println(e);
        }
    }

    @Test
    public void testGetAllEmployes() {
        List<Employe> employes = employeService.getAllEmployes();
        for (Employe e : employes) {
            System.out.println(e);
        }
    }
}
