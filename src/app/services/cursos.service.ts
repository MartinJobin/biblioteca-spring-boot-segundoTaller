import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class CursosService {

  constructor(private http: HttpClient) { }

  private API_CURSOS = 'http://localhost:3000/cursos'

  postCursos(curso: any): Observable<any> {
    return this.http.post(`${this.API_CURSOS}`, curso)
  }

  getCursos(): Observable<any> {
    return this.http.get(`${this.API_CURSOS}`)
  }

  getCursoById(id: string): Observable<any> {
    return this.http.get(`${this.API_CURSOS}/${id}`)
  }
}
