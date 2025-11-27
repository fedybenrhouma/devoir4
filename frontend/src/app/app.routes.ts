import { Routes } from '@angular/router';
import { EmployesComponent } from './features/projects/employes/employes.component';
import { AddEmployeComponent } from './features/projects/add-employe/add-employe.component';
import { UpdateEmployeComponent } from './features/projects/update-employe/update-employe.component';
import { ListeDepartementComponent } from './features/liste-departement/liste-departement.component';
import { LoginComponent } from './features/auth/login/login.component';
import { RegisterComponent } from './features/auth/register/register.component';
import { VerifEmailComponent } from './features/auth/verif-email/verif-email.component';
import { ForbiddenComponent } from './features/forbidden/forbidden.component';
import { employeGuard } from './core/guards/employe.guard';

export const routes: Routes = [
  { path: '', redirectTo: 'employes', pathMatch: 'full' },

  { path: 'employes', component: EmployesComponent },
  
  { path: 'add-employe', component: AddEmployeComponent, canActivate: [employeGuard] },
  
  { path: 'updateEmploye/:id', component: UpdateEmployeComponent, canActivate: [employeGuard] },
  
  { path: 'departements', component: ListeDepartementComponent },

  { path: 'login', component: LoginComponent },

  { path: 'register', component: RegisterComponent },

  { path: 'verifEmail', component: VerifEmailComponent },

  { path: 'app-forbidden', component: ForbiddenComponent },

  { path: '**', redirectTo: 'employes' },
];
