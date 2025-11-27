import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { Employe } from './../../shared/components/models/employe.model';
import { Departement } from './../../shared/components/models/departement.model';
import { environment } from '../../../environments/environment';
import { DepartementWrapped } from '../../shared/components/models/departementWrapped.model';

const httpOptions = {
  headers: new HttpHeaders({ 'Content-Type': 'application/json' })
};

@Injectable({
  providedIn: 'root'
})
export class EmployeService {
  private apiURL = environment.apiURL;
  private departementURL: string = 'http://localhost:8081/Entreprise/api/departements';

  constructor(private http: HttpClient) {}

  listEmployes(): Observable<Employe[]> {
    return this.http.get<Employe[]>(`${this.apiURL}`).pipe(
      map(employes => employes.map(employe => this.formatEmployeDates(employe)))
    );
  }

  listDepartements(): Observable<Departement[]> {
    return this.http.get<Departement[]>(this.departementURL);
  }

  ajouterEmploye(employe: Employe): Observable<Employe> {
    return this.http.post<Employe>(`${this.apiURL}`, employe, httpOptions);
  }

  supprimerEmploye(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiURL}/${id}`, httpOptions);
  }

  consulterEmploye(id: number): Observable<Employe> {
    return this.http.get<Employe>(`${this.apiURL}/${id}`).pipe(
      map(employe => this.formatEmployeDates(employe))
    );
  }

  updateEmploye(employe: Employe): Observable<Employe> {
    return this.http.put<Employe>(`${this.apiURL}`, employe, httpOptions);
  }

  rechercherParDepartement(idDepartement: number): Observable<Employe[]> {
    return this.http.get<Employe[]>(`${this.apiURL}/empsdep/${idDepartement}`);
  }

  rechercherParNom(nom: string): Observable<Employe[]> {
    return this.http.get<Employe[]>(`${this.apiURL}/empsByName/${nom}`);
  }

  ajouterDepartement(dep: Departement): Observable<Departement> {
    return this.http.post<Departement>(this.departementURL, dep, httpOptions);
  }

  updateDepartement(dep: Departement): Observable<Departement> {
    return this.http.put<Departement>(`${this.departementURL}/${dep.idDepartement}`, dep, httpOptions);
  }

  supprimerDepartement(id: number): Observable<void> {
    return this.http.delete<void>(`${this.departementURL}/${id}`, httpOptions);
  }

  private formatEmployeDates(employe: Employe): Employe {
    if (employe.dateEmbauche) {
      const date = new Date(employe.dateEmbauche);
      const year = date.getFullYear();
      const month = String(date.getMonth() + 1).padStart(2, '0');
      const day = String(date.getDate()).padStart(2, '0');
      employe.dateEmbauche = `${year}-${month}-${day}`;
    }
    return employe;
  }
}
