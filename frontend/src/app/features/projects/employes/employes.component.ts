import { EmployeService } from './../../../core/services/employe.service';
import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Employe } from '../../../shared/components/models/employe.model';
import { RouterLink } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-employes',
  standalone: true,
  imports: [FormsModule, CommonModule, RouterLink],
  templateUrl: './employes.component.html',
  styleUrls: ['./employes.component.css']
})
export class EmployesComponent implements OnInit {
  employes: Employe[] = [];
  newEmploye = new Employe();
  searchTerm: string = '';
  allEmployes: Employe[] = [];


constructor(
  private employeService: EmployeService,
  private toastr: ToastrService,
  public authService: AuthService
) {}

ngOnInit(): void {
  this.employeService.listEmployes().subscribe(emps => {
    this.allEmployes = emps;
    this.employes = emps;
  });
}
onSearch(): void {
  const term = this.searchTerm.toLowerCase().trim();
  if (!term) {
    this.employes = [...this.allEmployes];
    return;
  }
  this.employes = this.allEmployes.filter(employe =>
    employe.nomEmploye?.toLowerCase().includes(term) ||
    employe.departement?.nomDepartement?.toLowerCase().includes(term)
  );
}


supprimerEmploye(e: Employe): void {
  const confirmation = window.confirm(
    `Voulez-vous vraiment supprimer l'employé "${e.nomEmploye}" ?`
  );

  if (confirmation) {
    this.employeService.supprimerEmploye(e.idEmploye).subscribe({
      next: () => {
        this.toastr.success('Employé supprimé avec succès', 'Succès');
        this.employes = this.employes.filter(employe => employe.idEmploye !== e.idEmploye);
      },
      error: (err) => {
        console.error('Erreur lors de la suppression de l\'employé :', err);
        this.toastr.error('Une erreur est survenue lors de la suppression', 'Erreur');
      }
    });
  } else {
    this.toastr.info('Suppression annulée', 'Info');
  }
}


}
