import { Injectable } from '@angular/core';
import { ValidationErrors } from '@angular/forms';

@Injectable({
  providedIn: 'root',
})
export class ValidationService {
  message(errors: ValidationErrors | null, label: string): string | null {
    if (!errors) {
      return null;
    }
    if (errors['required']) {
      return `${label} is required.`;
    }
    if (errors['minlength']) {
      return `${label} must contain at least ${errors['minlength'].requiredLength} characters.`;
    }
    if (errors['pattern']) {
      return `Enter a valid ${label.toLowerCase()}.`;
    }
    return `Enter a valid ${label.toLowerCase()}.`;
  }
}
