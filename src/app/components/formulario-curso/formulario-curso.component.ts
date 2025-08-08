import { Component } from '@angular/core';
import { FormBuilder, FormGroup, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { CursosService } from '../../services/cursos.service';
import { CursoPipe } from '../../pipe/curso.pipe';

@Component({
  selector: 'app-formulario-curso',
  standalone: true,
  imports: [FormsModule, ReactiveFormsModule, CursoPipe],
  templateUrl: './formulario-curso.component.html',
  styleUrl: './formulario-curso.component.css'
})
export class FormularioCursoComponent {
  constructor(private formB: FormBuilder, private servicioCursos: CursosService) { }

  enviado: boolean = false;

  registroForm: FormGroup = this.formB.group({
    nivel: ['', Validators.required],
    paralelo: ['', Validators.required],
    materia: ['', Validators.required],
    campus: ['', Validators.required],
    cantidad: ['', Validators.required],
    profesor: ['', Validators.required],
  })

  registrar = (formulario: any) => {
    if (this.registroForm.valid) {
      this.enviado = true;
      //IMPRIMA EN CONSOLA UN MENSAJE DE REGISTRO EXITOSO Y LOS VALORES ENVIADOS
      console.log('Registro exitoso', this.registroForm.value)
      this.servicioCursos.postCursos(formulario.value).subscribe({
        next: (respuesta) => {
          console.log('Curso guardado:', respuesta);
          alert('Registro exitoso');
        },
        error: (error) => {
          console.error('Error al registrar curso:', error);
          alert('Ocurrió un error al registrar');
        }
      });

    } else {
      //muestra los errores
      this.registroForm.markAllAsTouched();
    }

  }

  //guardian candeactivate
  camposVacios = () => {
    return !this.enviado && Object.values(this.registroForm).some(valor => valor.trim?.() !== '');
  }
}
