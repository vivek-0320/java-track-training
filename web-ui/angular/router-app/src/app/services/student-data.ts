import { Injectable } from '@angular/core';
import { Auth } from './auth';

export interface StudentRecord {
  id: string;
  name: string;
  email: string;
  course: string;
}

export interface TrainingResult {
  studentId: string;
  studentName: string;
  course: string;
  score: number;
}

@Injectable({ providedIn: 'root' })
export class PortalDataService {
  private readonly students: StudentRecord[] = [
    {
      id: '1',
      name: 'Ava Patel',
      email: 'ava.patel@example.com',
      course: 'Angular Fundamentals',
    },
    {
      id: '2',
      name: 'Noah Kim',
      email: 'noah.kim@example.com',
      course: 'TypeScript Essentials',
    },
    {
      id: '3',
      name: 'Mia Garcia',
      email: 'mia.garcia@example.com',
      course: 'Web Development',
    },
  ];


  getStudents(): StudentRecord[] {
    return [...this.students];
  }

  getStudent(id: string | null): StudentRecord | undefined {
    return this.students.find((student) => student.id === id);
  }

  getResults(): TrainingResult[] {
    return [];
  }

  getCurrentStudent(): StudentRecord | undefined {
    return undefined;
  }

}
