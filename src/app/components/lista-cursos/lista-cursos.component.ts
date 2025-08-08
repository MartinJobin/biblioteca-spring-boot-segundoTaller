import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';

@Component({
  selector: 'app-lista-cursos',
  standalone: true,
  imports: [],
  templateUrl: './lista-cursos.component.html',
  styleUrl: './lista-cursos.component.css'
})
export class ListaCursosComponent {
cursos: any[] = [];

  constructor(private http: HttpClient) {
  }

  ngOnInit(): void{
    this.http.get<any[]>('http://localhost:3000/cursos').subscribe(
      curso=>{
        this.cursos=curso;
      }
    );
    
  }
}
