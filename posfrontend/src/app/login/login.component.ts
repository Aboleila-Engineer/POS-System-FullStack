
import { Component } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { Router } from '@angular/router';
import { ApiService } from '../services/api.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  username = '';
  password = '';
  loading = false;
  errorMessage = '';

  constructor(private api: ApiService, private router: Router) {}

  login(): void {
    if (this.loading) return;

    if (!this.username.trim() || !this.password) {
      this.errorMessage = 'Enter your username and password.';
      return;
    }

    this.loading = true;
    this.errorMessage = '';

    this.api.login(this.username.trim(), this.password).subscribe({
      next: (token: string) => {
        sessionStorage.setItem('token', token);
        this.password = '';
        this.loading = false;
        this.router.navigate(['/products']);
      },
      error: (error: HttpErrorResponse) => {
        this.errorMessage = error.status === 401
          ? 'Wrong username or password.'
          : 'Could not sign in. Try again.';
        this.loading = false;
      }
    });
  }
}
