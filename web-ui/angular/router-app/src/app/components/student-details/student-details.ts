import { Component } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { PortalDataService, StudentRecord, TrainingResult } from '../../services/student-data';

@Component({
  imports: [RouterLink],
  selector: 'app-student-details',
  styleUrl: './student-details.css',
  templateUrl: './student-details.html',
})
export class StudentDetails {
  student: StudentRecord | undefined;
  results: TrainingResult[] = [];

  constructor(
    private readonly route: ActivatedRoute,
    private readonly portal: PortalDataService,
  ) {
    this.route.paramMap.subscribe((params) => {
      this.student = this.portal.getStudent(params.get('id'));
      this.results = this.student
        ? this.portal.getResults().filter((result) => result.studentId === this.student?.id)
        : [];
    });
  }
}
