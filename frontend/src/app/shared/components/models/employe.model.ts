import { Departement } from './departement.model';

export class Employe {
  idEmploye!: number;
  nomEmploye!: string;
  poste!: string;
  dateEmbauche!: any;
  salaire!: string;
  departement!: Departement;
}
