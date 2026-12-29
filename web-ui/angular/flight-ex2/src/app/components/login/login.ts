import { Component } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth';
import { ValidationService } from '../../services/validation';

@Component({
  imports: [FormsModule],
  selector: 'app-login',
  styleUrl: './login.css',
  templateUrl: './login.html',
})
export class Login {
  username = '';
  password = '';
  error = '';

  constructor(
    public auth: AuthService,
    public router: Router,
    public validation: ValidationService,
  ) {}

  submit(form: NgForm): void {
    this.error = '';
    if (form.invalid) {
      return;
    }

    if (!this.auth.login(this.username.trim(), this.password)) {
      this.error = 'The username or password is incorrect.';
      return;
    }

    void this.router.navigate(['/dashboard']);
  }
}
