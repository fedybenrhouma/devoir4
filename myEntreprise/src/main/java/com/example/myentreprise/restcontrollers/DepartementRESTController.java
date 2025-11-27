package com.example.myentreprise.restcontrollers;

import com.example.myentreprise.entities.Departement;
import com.example.myentreprise.repos.DepartementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dep")
@CrossOrigin(origins = "http://localhost:4200")
public class DepartementRESTController {

    @Autowired
    private DepartementRepository departementRepository;

    @RequestMapping(method = RequestMethod.GET)
    public List<Departement> getAllDepartements() {
        return departementRepository.findAll();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Departement getDepartementById(@PathVariable("id") Long id) {
        return departementRepository.findById(id)
                .orElse(null);
    }
}
