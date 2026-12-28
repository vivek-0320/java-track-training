import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { Auth } from '../../services/auth';
import { ValidatorService } from '../../services/validator';

@Component({
  imports: [FormsModule, RouterLink],
  selector: 'app-register',
  templateUrl: './register.html',
})
export class Register {
  name = '';
  username = '';
  email = '';
  password = '';
  confirmPassword = '';
  errorMessage = '';
  successMessage = '';

  constructor(
    private readonly auth: Auth,
    private readonly validator: ValidatorService,
  ) {}

  register(): void {
    this.errorMessage = '';
    this.successMessage = '';

    const validationError = this.validator.validateRegistration({
      name: this.name,
      username: this.username,
      email: this.email,
      password: this.password,
      confirmPassword: this.confirmPassword,
    });
    if (validationError) {
      this.errorMessage = validationError;
      return;
    }

    if (!this.auth.register(this.name, this.username, this.email, this.password)) {
      this.errorMessage = 'That username or email is already registered.';
      return;
    }

    this.name = '';
    this.username = '';
    this.email = '';
    this.password = '';
    this.confirmPassword = '';
    this.successMessage = 'Account created. You can now sign in.';
  }
}
