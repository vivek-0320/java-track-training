import { Component } from '@angular/core';
import { Userdata } from '../../services/userdata';
import { FormsModule } from '@angular/forms';

@Component({
  imports: [FormsModule],
  selector: 'app-header',
  styleUrl: './header.css',
  templateUrl: './header.html',
})
export class Header {
  students: any[] = []
  courses: string[] = []
  selectedCourse: string = "All";

  constructor(private userdata: Userdata) {
    this.courses = this.userdata.getCourses();
    this.students = this.userdata.getStudents();
  }

  filterStudentsByCourse() {
    this.students = this.userdata.getStudentsByCourse(this.selectedCourse);
  }

  // getAllStudents() {
  //   this.students = this.userdata.getStudents();
  // }

  // getAngularStudents() {
  //   this.students = this.userdata.getStudentsByCourse("Angular");
  // }

  // getReactStudents() {
  //   this.students = this.userdata.getStudentsByCourse("React");
  // }
}
