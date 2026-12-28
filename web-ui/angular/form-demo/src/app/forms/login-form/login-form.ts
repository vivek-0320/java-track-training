import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { Forms, Student } from '../../services/forms';
import { MatCardModule } from '@angular/material/card';
import { Router } from '@angular/router';

@Component({
  imports: [
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatCardModule
],
  selector: 'app-login-form',
  styleUrl: './login-form.css',
  templateUrl: './login-form.html',
})
export class LoginForm {
  students: Student[] = [];
  loginForm: FormGroup;

  constructor(private fd:Forms, private fb:FormBuilder, private router: Router) {
    this.students = this.fd.getStudents();
    this.loginForm = this.fb.group({
      email: ['',[Validators.required,Validators.email]],
      password: ['',Validators.required]
    })
  }

  login() {
    // console.log(this.loginForm.value);
    const email = String(this.loginForm.value.email).trim().toLowerCase();
    const student = this.students.find(
      s => (s.email ?? '').trim().toLowerCase() === email,
    )
    if(!student) {
      alert("No student found with this email !");
      return;
    }
    if(student.password !== this.loginForm.value.password) {
      alert("Wrong password");
      return;
    }
    this.fd.setLoggedInStudent(student.email);
    this.router.navigate(['/user-details']);
  }
}
