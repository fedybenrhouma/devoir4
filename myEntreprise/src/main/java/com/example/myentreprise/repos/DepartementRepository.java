package com.example.myentreprise.repos;

import com.example.myentreprise.entities.Departement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;

@RepositoryRestResource(path = "departement")
@CrossOrigin("http://localhost:4200/")
@Repository
public interface DepartementRepository extends JpaRepository<Departement, Long> {
}
