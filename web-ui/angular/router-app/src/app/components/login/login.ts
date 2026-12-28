import { Component } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { Auth } from '../../services/auth';
import { ValidatorService } from '../../services/validator';

@Component({
  imports: [FormsModule, RouterLink],
  selector: 'app-login',
  styleUrl: './login.css',
  templateUrl: './login.html',
})
export class Login {
  username = '';
  password = '';
  errorMessage = '';

  constructor(
    private readonly auth: Auth,
    private readonly router: Router,
    private readonly validator: ValidatorService,
  ) {}

  login(): void {
    this.errorMessage = '';

    const validationError = this.validator.validateLogin(this.username, this.password);
    if (validationError) {
      this.errorMessage = validationError;
      return;
    }

    if (this.auth.login(this.username, this.password)) {
      void this.router.navigate(['/students']);
    } else {
      this.errorMessage = 'Invalid username or password';
    }
  }
}
