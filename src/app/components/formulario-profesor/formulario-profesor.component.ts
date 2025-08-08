import { Component } from '@angular/core';
import { FormBuilder, FormGroup, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { ProfesoresService } from '../../services/profesores.service';

@Component({
  selector: 'app-formulario-profesor',
  standalone: true,
  imports: [FormsModule, ReactiveFormsModule],
  templateUrl: './formulario-profesor.component.html',
  styleUrl: './formulario-profesor.component.css'
})
export class FormularioProfesorComponent {
  constructor (private formB: FormBuilder, private servicioProfesores: ProfesoresService){}

  enviado: boolean = false;

  registroForm: FormGroup= this.formB.group({
    email:['', [Validators.required, Validators.email]],
    password:['', [Validators.required, Validators.minLength(6), Validators.maxLength(10)]],
    nombre:['', Validators.required],
    apellido:['', Validators.required],
    telefono:['', Validators.required],
    profesion:['', Validators.required], 
  })

  registrar=(formulario:any)=>{
    if(this.registroForm.valid){
      this.enviado=true;
      //IMPRIMA EN CONSOLA UN MENSAJE DE REGISTRO EXITOSO Y LOS VALORES ENVIADOS
      console.log('Registro exitoso', this.registroForm.value)
      this.servicioProfesores.postProfesor(formulario.value).subscribe({
  next: (respuesta) => {
    console.log('Profesor guardado:', respuesta);
    alert('Registro exitoso');
  },
  error: (error) => {
    console.error('Error al registrar profesor:', error);
    alert('Ocurrió un error al registrar');
  }
});

    }else{
      //muestra los errores
      this.registroForm.markAllAsTouched();
    }

  }

  //guardian candeactivate
  camposVacios = () => {
    return !this.enviado && Object.values(this.registroForm).some(valor => valor.trim?.() !== '');
  }
}
