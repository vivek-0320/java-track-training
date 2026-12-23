import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class StudentData {
  students = [
    { id: 1, name: 'Rahul', marks: 85, attendance: 90, active: true },
    { id: 2, name: 'Priya', marks: 35, attendance: 60, active: true },
    { id: 3, name: 'Amit', marks: 65, attendance: 75, active: false },
    { id: 4, name: 'Sneha', marks: 90, attendance: 95, active: true },
    { id: 5, name: 'Karan', marks: 95, attendance: 85, active: true }
  ];

  getStudents() {
    return this.students;
  }

  getPassedStudents() {
    return this.students.filter(s => s.marks >= 40)
  }

  getFailedStudents() {
    return this.students.filter(s => s.marks < 40)
  }

}
