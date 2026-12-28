import { Component } from '@angular/core';
import {
  FormArray,
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  ValidatorFn,
  Validators,
} from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatRadioModule } from '@angular/material/radio';
import { MatSelectModule } from '@angular/material/select';
import { Router } from '@angular/router';
import { Forms, Student } from '../../services/forms';

@Component({
  imports: [
    ReactiveFormsModule,
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatCheckboxModule,
    MatRadioModule,
    MatSelectModule,
  ],
  selector: 'app-reactive-form',
  styleUrl: './reactive-form.css',
  templateUrl: './reactive-form.html',
})
export class ReactiveForm {
  readonly courses = ['Java', 'Python', 'AI', 'React'];
  readonly qualifications = [
    'High School',
    'Diploma',
    "Bachelor's Degree",
    "Master's Degree",
    'Doctorate',
  ];
  readonly skillOptions = ['Java', 'Python', 'Angular', 'React', 'SQL', 'AWS'];
  readonly maxDate = this.getTodayDate();
  readonly displayedColumns = [
    'name',
    'email',
    'dateOfBirth',
    'mobileNumber',
    'address',
    'qualification',
    'skills',
    'experience',
    'previousCompany',
    'actions',
  ];

  students: Student[] = [];
  studentForm: FormGroup;
  editingIndex: number | null = null;
  submitAttempted = false;

  private readonly nameValidator = Validators.pattern(/^[\p{L} ]+$/u);
  private readonly emailUniqueValidator: ValidatorFn = (control) => {
    const email = String(control.value ?? '').trim().toLowerCase();
    const duplicate = this.students.some(
      (student, index) =>
        index !== this.editingIndex &&
        (student.email ?? '').trim().toLowerCase() === email,
    );
    return duplicate ? { emailTaken: true } : null;
  };
  private readonly dateNotInFutureValidator: ValidatorFn = (control) =>
    control.value && control.value > this.maxDate
      ? { futureDate: true }
      : null;
  private readonly atLeastOneSkillValidator: ValidatorFn = (control) =>
    control.value.some((selected: boolean) => selected)
      ? null
      : { required: true };
  private readonly passwordsMatchValidator: ValidatorFn = (control) => {
    const password = control.get('password')?.value;
    const confirmPassword = control.get('confirmPassword')?.value;
    return password === confirmPassword ? null : { passwordMismatch: true };
  };

  constructor(
    private readonly fs: Forms,
    private readonly fb: FormBuilder,
    private readonly router: Router,
  ) {
    this.studentForm = this.fb.group(
      {
        name: ['', [Validators.required, this.nameValidator]],
        email: ['', [Validators.required, Validators.email, this.emailUniqueValidator]],
        password: ['', [Validators.required, Validators.minLength(8)]],
        confirmPassword: ['', Validators.required],
        gender: ['', Validators.required],
        course: ['', Validators.required],
        agree: [false, Validators.requiredTrue],
        dateOfBirth: ['', [Validators.required, this.dateNotInFutureValidator]],
        mobileNumber: ['', [Validators.required, Validators.pattern(/^[0-9]{10}$/)]],
        address: ['', [Validators.required, Validators.minLength(10)]],
        qualification: ['', Validators.required],
        skills: this.fb.array(
          this.skillOptions.map(() => this.fb.control(false)),
          this.atLeastOneSkillValidator,
        ),
        experience: ['', Validators.required],
        previousCompany: [''],
      },
      { validators: this.passwordsMatchValidator },
    );
    this.loadStudents();
  }

  get skillsFormArray(): FormArray {
    return this.studentForm.get('skills') as FormArray;
  }

  get selectedSkills(): string[] {
    return this.skillsFormArray.controls
      .map((control, index) => (control.value ? this.skillOptions[index] : null))
      .filter((skill): skill is string => skill !== null);
  }

  saveStudent(): void {
    this.submitAttempted = true;
    if (this.studentForm.invalid) {
      this.studentForm.markAllAsTouched();
      return;
    }

    const formValue = this.studentForm.getRawValue();
    const student: Student = {
      name: formValue.name.trim(),
      email: formValue.email.trim(),
      password:
        formValue.password ||
        (this.editingIndex === null
          ? undefined
          : this.students[this.editingIndex]?.password),
      gender: formValue.gender,
      course: formValue.course,
      dateOfBirth: formValue.dateOfBirth,
      mobileNumber: formValue.mobileNumber,
      address: formValue.address,
      qualification: formValue.qualification,
      skills: this.selectedSkills,
      experience: formValue.experience,
      previousCompany:
        formValue.experience === 'Experienced' ? formValue.previousCompany : '',
    };

    if (this.editingIndex === null) {
      if (!this.fs.addStudent(student)) {
        this.studentForm.get('email')?.setErrors({ emailTaken: true });
        this.studentForm.markAllAsTouched();
        return;
      }
    } else {
      this.fs.updateStudent(this.editingIndex, student);
    }

    this.loadStudents();
    this.resetForm();
    this.router.navigate(['/login']);
  }

  editStudent(index: number): void {
    const student = this.students[index];
    if (!student) {
      return;
    }

    this.editingIndex = index;
    this.setPasswordValidators(false);
    this.studentForm.patchValue({
      name: student.name,
      email: student.email,
      gender: student.gender,
      course: student.course,
      dateOfBirth: student.dateOfBirth ?? '',
      mobileNumber: student.mobileNumber ?? '',
      address: student.address ?? '',
      qualification: student.qualification ?? '',
      experience: student.experience ?? '',
      previousCompany: student.previousCompany ?? '',
      password: '',
      confirmPassword: '',
      agree: true,
    });

    const chosenSkills = new Set(student.skills ?? []);
    this.skillsFormArray.patchValue(
      this.skillOptions.map((skill) => chosenSkills.has(skill)),
    );
    this.studentForm.get('email')?.updateValueAndValidity();
    this.studentForm.markAsUntouched();
  }

  deleteStudent(index: number): void {
    if (!confirm('Are you sure you want to delete this student?')) {
      return;
    }

    this.fs.deleteStudent(index);
    if (this.editingIndex === index) {
      this.resetForm();
    } else if (this.editingIndex !== null && index < this.editingIndex) {
      this.editingIndex--;
    }
    this.loadStudents();
  }

  resetForm(): void {
    this.editingIndex = null;
    this.submitAttempted = false;
    this.studentForm.reset({
      name: '',
      email: '',
      password: '',
      confirmPassword: '',
      gender: '',
      course: '',
      agree: false,
      dateOfBirth: '',
      mobileNumber: '',
      address: '',
      qualification: '',
      experience: '',
      previousCompany: '',
    });
    this.skillsFormArray.reset(this.skillOptions.map(() => false));
    this.setPasswordValidators(true);
    this.studentForm.markAsUntouched();
    this.studentForm.markAsPristine();
  }

  private setPasswordValidators(required: boolean): void {
    const password = this.studentForm.get('password');
    const confirmPassword = this.studentForm.get('confirmPassword');

    if (required) {
      password?.setValidators([Validators.required, Validators.minLength(8)]);
      confirmPassword?.setValidators(Validators.required);
    } else {
      password?.setValidators(Validators.minLength(8));
      confirmPassword?.clearValidators();
    }

    password?.updateValueAndValidity();
    confirmPassword?.updateValueAndValidity();
    this.studentForm.updateValueAndValidity();
  }

  private loadStudents(): void {
    this.students = this.fs.getStudents();
  }

  private getTodayDate(): string {
    const today = new Date();
    const year = today.getFullYear();
    const month = String(today.getMonth() + 1).padStart(2, '0');
    const day = String(today.getDate()).padStart(2, '0');
    return `${year}-${month}-${day}`;
  }
}
