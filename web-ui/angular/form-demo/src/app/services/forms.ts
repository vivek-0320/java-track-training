import { Injectable } from '@angular/core';

export interface Student {
  name: string;
  email: string;
  password?: string;
  gender: string;
  course: string;
  dateOfBirth?: string;
  mobileNumber?: string;
  address?: string;
  qualification?: string;
  skills?: string[];
  experience?: string;
  previousCompany?: string;
}


@Injectable({ providedIn: 'root' })
export class Forms {
  private storageKey = 'students';
  private loggedInKey = 'loggedInStudentEmail';

  getStudents(): Student[] {
    const data = localStorage.getItem(this.storageKey);
    if (!data) {
      return [];
    }

    try {
      const students = JSON.parse(data) as Student[] | Student;
      return Array.isArray(students) ? students : [students];
    } catch {
      localStorage.removeItem(this.storageKey);
      return [];
    }
  }

  addStudent(student: Student): boolean {
    const students = this.getStudents();
    const email = (student.email ?? '').trim().toLowerCase();
    if (!email || students.some(
      (existing) => (existing.email ?? '').trim().toLowerCase() === email,
    )) {
      return false;
    }

    students.push(student);
    localStorage.setItem(this.storageKey, JSON.stringify(students));
    return true;
  }

  updateStudent(index: number, student: Student): void {
    const students = this.getStudents();
    students[index] = student;
    localStorage.setItem(this.storageKey, JSON.stringify(students));
  }

  deleteStudent(index: number): void {
    const students = this.getStudents();
    students.splice(index, 1);
    localStorage.setItem(this.storageKey, JSON.stringify(students));
  }

  setLoggedInStudent(email: string): void {
    sessionStorage.setItem(this.loggedInKey, email.trim().toLowerCase());
  }

  getLoggedInStudent(): Student | null {
    const email = sessionStorage.getItem(this.loggedInKey);
    if (!email) {
      return null;
    }

    return this.getStudents().find(
      (student) => (student.email ?? '').trim().toLowerCase() === email,
    ) ?? null;
  }

  logout(): void {
    sessionStorage.removeItem(this.loggedInKey);
  }
}
