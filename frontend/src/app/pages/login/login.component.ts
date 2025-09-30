import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { RouterModule, Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { environment } from '../../environment';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  username = '';
  password = '';
  errorMessage = '';

  private apiUrl = environment.apiUrl+'/auth';
  constructor(private http: HttpClient, private router: Router, private authService: AuthService) {}

  login() {
  this.http.post(this.apiUrl+'/login', { 
    username: this.username,
    password: this.password
  }, { responseType: 'text' })
  .subscribe({
    next: (res: string) => {
      // Marca al usuario como logueado usando AuthService
      this.authService.login('fake-token'); 
      // Redirige a la página de notas
      this.router.navigate(['/notes']);
    },
    error: () => {
      this.errorMessage = 'Invalid username or password';
    }
  });
}

}
