import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { ProfesoresService } from './profesores.service';
import { map, Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AutenticationService {
  constructor(private http: HttpClient, private servicioProfesores: ProfesoresService) { }

  login(email: string, password: string): Observable<boolean> {
    return this.servicioProfesores.getProfesor().pipe(
      map((clientes: any[]) => {
        const clienteEncontrado = clientes.find(c => c.email === email);
        if (clienteEncontrado && clienteEncontrado.password === password) {
          localStorage.setItem('user', email);
          return true;
        }
        return false;
      })
    );
  }

  sesionIniciada = () => {
    return localStorage.getItem('user') !== null;
  }

  logout = () => {
    localStorage.removeItem('user');
  }
}
