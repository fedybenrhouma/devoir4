import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { Departement } from '../../shared/components/models/departement.model';
import { EmployeService } from '../../core/services/employe.service';
import { AuthService } from '../../core/services/auth.service';

@Component({
  selector: 'app-liste-departement',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './liste-departement.component.html',
  styleUrls: ['./liste-departement.component.css']
})
export class ListeDepartementComponent implements OnInit {
  departements!: Departement[];
  editMode: boolean = false;
  currentDepartement = new Departement();
  newDepartement = new Departement();
  message: string = '';

  constructor(
    private employeService: EmployeService,
    public authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadDepartements();
  }

  loadDepartements() {
    this.employeService.listDepartements().subscribe(deps => {
      this.departements = deps;
    });
  }

  addDepartement() {
    if (!this.newDepartement.nomDepartement) {
      this.message = 'Le nom du département est obligatoire';
      return;
    }

    this.employeService.ajouterDepartement(this.newDepartement).subscribe({
      next: (dep) => {
        console.log('Département ajouté:', dep);
        this.loadDepartements();
        this.newDepartement = new Departement();
        this.message = 'Département ajouté avec succès';
      },
      error: (err) => {
        console.error('Erreur:', err);
        this.message = 'Erreur lors de l\'ajout du département';
      }
    });
  }

  editDepartement(dep: Departement) {
    this.editMode = true;
    this.currentDepartement = { ...dep };
  }

  updateDepartement() {
    this.employeService.updateDepartement(this.currentDepartement).subscribe({
      next: (dep) => {
        console.log('Département modifié:', dep);
        this.loadDepartements();
        this.editMode = false;
        this.currentDepartement = new Departement();
        this.message = 'Département modifié avec succès';
      },
      error: (err) => {
        console.error('Erreur:', err);
        this.message = 'Erreur lors de la modification';
      }
    });
  }

  deleteDepartement(dep: Departement) {
    if (!dep.idDepartement) {
      this.message = 'ID de département invalide';
      return;
    }
    
    if (confirm(`Voulez-vous vraiment supprimer le département "${dep.nomDepartement}" ?`)) {
      this.employeService.supprimerDepartement(dep.idDepartement).subscribe({
        next: () => {
          console.log('Département supprimé');
          this.loadDepartements();
          this.message = 'Département supprimé avec succès';
        },
        error: (err) => {
          console.error('Erreur:', err);
          this.message = 'Erreur lors de la suppression (employés associés?)';
        }
      });
    }
  }

  cancelEdit() {
    this.editMode = false;
    this.currentDepartement = new Departement();
  }
}
