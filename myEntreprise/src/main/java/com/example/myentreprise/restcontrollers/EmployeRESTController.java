package com.example.myentreprise.restcontrollers;

import com.example.myentreprise.entities.Employe;
import com.example.myentreprise.service.EmployeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeRESTController {

    @Autowired
    private EmployeService employeService;

    @RequestMapping(method = RequestMethod.GET)
    public List<Employe> getAllEmployes() {
        return employeService.getAllEmployes();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Employe getEmployeById(@PathVariable("id") Long id) {
        return employeService.getEmploye(id);
    }

    @RequestMapping(method = RequestMethod.POST)
    @CrossOrigin(origins = "http://localhost:4200")
    public Employe createEmploye(@RequestBody Employe employe) {
        return employeService.saveEmploye(employe);
    }

    @RequestMapping(method = RequestMethod.PUT)
    public Employe updateEmploye(@RequestBody Employe employe) {
        return employeService.updateEmploye(employe);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void deleteEmploye(@PathVariable("id") Long id) {
        employeService.deleteEmployeById(id);
    }

    @RequestMapping(value = "/empsdep/{idDep}", method = RequestMethod.GET)
    public List<Employe> getEmployesByDepId(@PathVariable("idDep") Long idDep) {
        return employeService.findByDepartementIdDepartement(idDep);
    }

    @RequestMapping(value = "/empsByName/{nom}", method = RequestMethod.GET)
    public List<Employe> findByNomEmployeContains(@PathVariable("nom") String nom) {
        return employeService.findByNomEmployeContains(nom);
    }
}
