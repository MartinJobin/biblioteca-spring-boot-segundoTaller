import { Component } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { AutenticationService } from '../../services/autentication.service';

@Component({
  selector: 'app-nav',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './nav.component.html',
  styleUrl: './nav.component.css'
})
export class NavComponent {

  constructor(public authServicio: AutenticationService, private router: Router) { }
  error: string = '';

  logout = () => {
    this.authServicio.logout();
    this.router.navigateByUrl('/');
    
  }

}
