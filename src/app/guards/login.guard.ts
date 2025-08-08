import { inject } from '@angular/core';
import { CanActivateFn } from '@angular/router';
import { AutenticationService } from '../services/autentication.service';

export const loginGuard: CanActivateFn = (route, state) => {
  const authServicio=inject(AutenticationService);
  return !authServicio.sesionIniciada();
};
