import { HttpClient } from '@angular/common/http';
import { CanActivateFn, Router } from '@angular/router';
import { ProfesoresService } from '../services/profesores.service';
import { inject } from '@angular/core';
import { AutenticationService } from '../services/autentication.service';

export const autenticaGuard: CanActivateFn = (route, state) => {

  const router = inject(Router);
  const authServicio = inject(AutenticationService);

  if (authServicio.sesionIniciada()) {
    return true;
  } else {
    localStorage.setItem('redirectUrl', state.url)
    return router.parseUrl('/login');
  }
};
