import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { PortalDataService } from '../../services/student-data';

@Component({
  imports: [RouterLink],
  selector: 'app-student',
  styleUrl: './student.css',
  templateUrl: './student.html',
})
export class Student {
  constructor(private readonly portal: PortalDataService) {}

  get students() {
    return this.portal.getStudents();
  }
}
