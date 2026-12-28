import { Injectable } from '@angular/core';

export interface RegistrationDetails {
  name: string;
  username: string;
  email: string;
  password: string;
  confirmPassword: string;
}

@Injectable({ providedIn: 'root' })
export class ValidatorService {
  validateLogin(username: string, password: string): string | null {
    if (!username.trim() || !password) {
      return 'Enter both your username and password.';
    }
    return null;
  }

  validateRegistration(details: RegistrationDetails): string | null {
    if (
      !details.name.trim() ||
      !details.username.trim() ||
      !details.email.trim() ||
      !details.password ||
      !details.confirmPassword
    ) {
      return 'Complete all fields to create your account.';
    }

    if (!/^[a-zA-Z0-9._-]{3,20}$/.test(details.username.trim())) {
      return 'Username must be 3-20 characters using letters, numbers, dots, underscores, or hyphens.';
    }

    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(details.email.trim())) {
      return 'Enter a valid email address.';
    }

    if (details.password.length < 8) {
      return 'Password must be at least 8 characters.';
    }

    if (details.password !== details.confirmPassword) {
      return 'Passwords do not match.';
    }

    return null;
  }
}
