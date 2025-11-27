import { Departement } from "./departement.model";

export class DepartementWrapped {
  _embedded!: { departements: Departement[] };
}
