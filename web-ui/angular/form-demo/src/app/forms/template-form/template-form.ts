import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatRadioModule } from '@angular/material/radio';
import { MatSelectModule } from '@angular/material/select';
import { MatTableModule } from '@angular/material/table';
import { Forms, Student } from '../../services/forms';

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
    MatTableModule,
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
  students: Student[] = [];
  displayedColumns = ['name', 'email', 'gender', 'course'];
  constructor(private fs: Forms) {
    this.loadStudents();
  }
  saveStudents() {
    const stuData = {
      name: this.student.name,
      email: this.student.email,
      gender: this.student.gender,
      course: this.student.course,
    };
    this.fs.addStudent(stuData);
    this.loadStudents();
    alert('student registered');
  }
  loadStudents() {
    this.students = this.fs.getStudents();
  }
}