import { Routes } from '@angular/router';
import { FormularioCursoComponent } from './components/formulario-curso/formulario-curso.component';
import { ListaCursosComponent } from './components/lista-cursos/lista-cursos.component';
import { HomeComponent } from './pages/home/home.component';
import { FormularioProfesorComponent } from './components/formulario-profesor/formulario-profesor.component';
import { LoginComponent } from './components/login/login.component';
import { autenticaGuard } from './guards/autentica.guard';

export const routes: Routes = [
    { path: 'home', component: HomeComponent },
    { path: 'login', component: LoginComponent },
    { path: 'formularioCurso', component: FormularioCursoComponent, canActivate:[autenticaGuard] },
    { path: 'formularioProfesor', component: FormularioProfesorComponent },
    { path: 'listaCursos', component: ListaCursosComponent, canActivate:[autenticaGuard] },

    { path: '', redirectTo: '/home', pathMatch: 'full' },
    { path: '**', component: HomeComponent }
];
