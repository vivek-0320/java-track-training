import { Component } from '@angular/core';
import { StudentData } from '../../services/student-data';

@Component({
  imports: [],
  selector: 'app-dashboard',
  styleUrl: './dashboard.css',
  templateUrl: './dashboard.html',
})
export class Dashboard {
  students : any[] = []
  showAttendance : boolean = true

  constructor(private sc:StudentData) {
    this.students = this.sc.getStudents()
  }

  toggleAttendance() {
    this.showAttendance = !this.showAttendance
  }

  getAttendanceColor(marks:number) {
    if(marks > 75)
      return "green"
    else if(marks > 60 && marks <= 75)
      return "orange"
    else
      return "red"
  }

  loadAll() {
    this.students = this.sc.getStudents();
  }

  loadPassedStudents() {
    this.students = this.sc.getPassedStudents();
  }

  loadFailedStudents() {
    this.students = this.sc.getFailedStudents();
  }

  loadStudentCount() {
    return this.students.length;
  }

  isPass(marks: number) {
    return marks >= 40
  }

}
