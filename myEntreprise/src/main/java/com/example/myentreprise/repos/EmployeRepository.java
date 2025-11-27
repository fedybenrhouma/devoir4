package com.example.myentreprise.repos;

import com.example.myentreprise.entities.Employe;
import com.example.myentreprise.entities.Departement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(path = "rest")
public interface EmployeRepository extends JpaRepository<Employe, Long> {
    List<Employe> findByNomEmploye(String nom);
    List<Employe> findByNomEmployeContains(String nom);
    
    @Query("select e from Employe e order by e.nomEmploye ASC, e.salaire DESC")
    List<Employe> trierEmployesNomsSalaire();
    
    @Query("select e from Employe e where e.departement = ?1")
    List<Employe> findByDepartement(Departement departement);
    
    List<Employe> findByDepartementIdDepartement(Long id);
    
    List<Employe> findByOrderByNomEmployeAsc();
    
    @Query("select e from Employe e order by e.nomEmploye ASC, e.salaire DESC")
    List<Employe> trierEmployes();
}
