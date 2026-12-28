import { Component } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { Router } from '@angular/router';
import { Forms, Student } from '../../services/forms';

@Component({
  selector: 'app-user-details',
  imports: [MatCardModule, MatButtonModule],
  templateUrl: './user-details.html',
  styleUrl: './user-details.css',
})
export class UserDetails {
  student: Student | null;

  constructor(
    private readonly forms: Forms,
    private readonly router: Router,
  ) {
    this.student = this.forms.getLoggedInStudent();
    if (!this.student) {
      this.router.navigate(['/login']);
    }
  }

  logout(): void {
    this.forms.logout();
    this.router.navigate(['/login']);
  }
}
