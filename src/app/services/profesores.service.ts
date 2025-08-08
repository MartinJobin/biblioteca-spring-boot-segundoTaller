import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ProfesoresService {
   constructor(private http: HttpClient) { }

  private API_PROFESORES = 'http://localhost:3000/profesores'

  postProfesor(profesor: any): Observable<any> {
    return this.http.post(`${this.API_PROFESORES}`, profesor)
  }

  getProfesor(): Observable<any> {
    return this.http.get(`${this.API_PROFESORES}`)
  }

  getProfesorById(id: string): Observable<any> {
    return this.http.get(`${this.API_PROFESORES}/${id}`)
  }
}
