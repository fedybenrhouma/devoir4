import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { Employe } from '../../../shared/components/models/employe.model';
import { Departement } from '../../../shared/components/models/departement.model';
import { EmployeService } from '../../../core/services/employe.service';

@Component({
  selector: 'app-add-employe',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './add-employe.component.html',
  styleUrls: ['./add-employe.component.css']
})
export class AddEmployeComponent implements OnInit {
  newEmploye = new Employe();
  departements!: Departement[];
  message: string = '';

  constructor(
    private employeService: EmployeService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.employeService.listDepartements().subscribe(deps => {
      this.departements = deps;
    });
  }

  addEmploye() {
    this.employeService.ajouterEmploye(this.newEmploye).subscribe({
      next: (emp) => {
        console.log('Employé ajouté:', emp);
        this.router.navigate(['employes']);
      },
      error: (err) => {
        console.error('Erreur lors de l\'ajout:', err);
        if (err.status === 403) {
          this.message = 'Accès refusé: Vous devez être ADMIN pour ajouter un employé';
        } else {
          this.message = 'Erreur lors de l\'ajout de l\'employé';
        }
      }
    });
  }
}
