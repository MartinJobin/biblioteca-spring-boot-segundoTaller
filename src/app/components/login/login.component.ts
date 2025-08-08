import { Component } from '@angular/core';
import { AutenticationService } from '../../services/autentication.service';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  email: string = '';
  password: string = '';
  error: string = '';

  constructor(private authServicio: AutenticationService, private router: Router) { }

  login = () => {
    this.authServicio.login(this.email, this.password).subscribe((sesionExitosa) => {
      if (sesionExitosa) {
        const redireccion = localStorage.getItem('redirectUrl') || '/productos';
        localStorage.removeItem('redirectUrl');
        this.router.navigateByUrl(redireccion);
      } else {
        this.error = "Usuario o contraseña incorrectos";
      }
    }, error => {
      this.error = "Error al intentar iniciar sesión";
      console.error(error);
    });
  }
}
