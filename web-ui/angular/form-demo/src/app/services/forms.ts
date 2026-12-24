import { Injectable } from '@angular/core';

export interface Student {
  name: string;
  email: string;
  gender: string;
  course: string;
}

@Injectable({ providedIn: 'root' })
export class Forms {
  private storageKey = 'students';

  getStudents(): Student[] {
    const data = localStorage.getItem(this.storageKey);
    if (!data) {
      return [];
    }

    const students = JSON.parse(data) as Student[] | Student;
    return Array.isArray(students) ? students : [students];
  }

  addStudent(student: Student): void {
    const students = this.getStudents();
    students.push(student);
    localStorage.setItem(this.storageKey, JSON.stringify(students));
  }
}
