import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { Employe } from '../../../shared/components/models/employe.model';
import { Departement } from '../../../shared/components/models/departement.model';
import { EmployeService } from '../../../core/services/employe.service';

@Component({
  selector: 'app-update-employe',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './update-employe.component.html',
  styleUrls: ['./update-employe.component.css']
})
export class UpdateEmployeComponent implements OnInit {
  currentEmploye = new Employe();
  departements!: Departement[];
  message: string = '';

  constructor(
    private employeService: EmployeService,
    private activatedRoute: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.employeService.listDepartements().subscribe(deps => {
      this.departements = deps;
    });

    this.employeService.consulterEmploye(this.activatedRoute.snapshot.params['id']).subscribe(emp => {
      this.currentEmploye = emp;
    });
  }

  updateEmploye() {
    this.employeService.updateEmploye(this.currentEmploye).subscribe({
      next: (emp) => {
        console.log('Employé modifié:', emp);
        this.router.navigate(['employes']);
      },
      error: (err) => {
        console.error('Erreur lors de la modification:', err);
        this.message = 'Erreur lors de la modification de l\'employé';
      }
    });
  }
}
