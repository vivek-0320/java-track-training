import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class Userdata {
  constructor() { }

  private studentsMarks = [
    { id: 1, name: 'Rahul', course: "Angular", marks: 85 },
    { id: 2, name: 'Priya', course: "React", marks: 92 },
    { id: 3, name: 'Amit', course: "Vue", marks: 35 },
    { id: 4, name: 'Sneha', course: "Angular", marks: 68 },
    { id: 5, name: 'Karan', course: "React", marks: 28 }
  ];

  getStudents() {
    return this.studentsMarks;
  }

  getCourses() {
    return [...new Set(this.studentsMarks.map(student => student.course))];
  }

  getStudentsByCourse(course: string) {
    if(course === "All") {
      return this.studentsMarks;
    }
    return this.studentsMarks.filter(student => student.course === course);
  }
}
