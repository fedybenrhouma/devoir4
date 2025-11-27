package com.example.myentreprise;

import com.example.myentreprise.entities.Employe;
import com.example.myentreprise.entities.Departement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

@SpringBootApplication
public class MyEntrepriseApplication implements CommandLineRunner {
    @Autowired
    private RepositoryRestConfiguration repositoryRestConfiguration;
    public static void main(String[] args) {
        SpringApplication.run(MyEntrepriseApplication.class, args);
    }
    public void run(String... args) throws Exception {
    repositoryRestConfiguration.exposeIdsFor(Employe.class, Departement.class);
    }


}
