import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatRadioModule } from '@angular/material/radio';
import { MatSelectModule } from '@angular/material/select';
import { Router } from '@angular/router';
import { Forms } from '../../services/forms';

@Component({
  selector: 'app-template-form',
  imports: [
    FormsModule,
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatCheckboxModule,
    MatRadioModule,
    MatSelectModule,
  ],
  templateUrl: './template-form.html',
  styleUrl: './template-form.css',
})
export class TemplateForm {
  student = {
    name: '',
    email: '',
    password: '',
    gender: '',
    course: '',
    agree: false,
  };
  courses = ['Java', 'Python', 'AI', 'React'];
  constructor(private fs: Forms, private router: Router) {}

  saveStudents() {
    const email = this.student.email.trim();
    if (!email) {
      return;
    }

    const stuData = {
      name: this.student.name.trim(),
      email,
      password: this.student.password,
      gender: this.student.gender,
      course: this.student.course,
    };

    if (!this.fs.addStudent(stuData)) {
      alert('A student is already registered with this email.');
      return;
    }

    this.student = {
      name: '',
      email: '',
      password: '',
      gender: '',
      course: '',
      agree: false,
    };
    this.router.navigate(['/login']);
  }
}