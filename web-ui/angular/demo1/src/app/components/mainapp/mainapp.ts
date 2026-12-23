import { Component } from '@angular/core';
import { Footer } from '../footer/footer';
import { Header } from '../header/header';

@Component({
  imports: [Header, Footer],
  selector: 'app-mainapp',
  styleUrl: './mainapp.css',
  templateUrl: './mainapp.html',
})
export class Mainapp {
  students: string[] = [
    'Rahul',
    'Priya',
    'Amit',
    'Sneha',
    'Karan'
  ];

  products = [
    { id: 101, name: 'Laptop', price: 55000 },
    { id: 102, name: 'Mobile', price: 25000 },
    { id: 103, name: 'Keyboard', price: 1500 },
    { id: 104, name: 'Mouse', price: 800 },
    { id: 105, name: 'Monitor', price: 12000 }
  ];

  employees = [
    { id: 1, name: 'Amit', department: 'IT', salary: 50000, active: true },
    { id: 2, name: 'Priya', department: 'HR', salary: 40000, active: false },
    { id: 3, name: 'Rahul', department: 'IT', salary: 65000, active: true },
    { id: 4, name: 'Sneha', department: 'Finance', salary: 45000, active: true }
  ];

  cartItems = [
    { id: 1, name: 'Laptop', price: 50000, quantity: 1 },
    { id: 2, name: 'Mouse', price: 800, quantity: 2 },
    { id: 3, name: 'Keyboard', price: 1500, quantity: 1 },
    { id: 4, name: 'Headphones', price: 2000, quantity: 2 }
  ];

  courses = [
    {
      name: 'Full Stack Development',
      duration: '3 Months',
      topics: ['HTML', 'CSS', 'JavaScript', 'Angular']
    },
    {
      name: 'Python Development',
      duration: '2 Months',
      topics: ['Python', 'Django', 'MySQL']
    },
    {
      name: 'Cloud Computing',
      duration: '1 Month',
      topics: ['AWS', 'Docker', 'Kubernetes']
    }
  ];

  studentsMarks = [
    { id: 1, name: 'Rahul', marks: 85 },
    { id: 2, name: 'Priya', marks: 92 },
    { id: 3, name: 'Amit', marks: 35 },
    { id: 4, name: 'Sneha', marks: 68 },
    { id: 5, name: 'Karan', marks: 28 }
  ];

  get grandTotal(): number {
    return this.cartItems.reduce((total, item) => total + item.price * item.quantity, 0);
  }

  get classAverage(): number {
    if (this.studentsMarks.length === 0) {
      return 0;
    }

    const totalMarks = this.studentsMarks.reduce((total, student) => total + student.marks, 0);
    return totalMarks / this.studentsMarks.length;
  }

  get highestScorer() {
    return this.studentsMarks.length
      ? this.studentsMarks.reduce((highest, student) =>
          student.marks > highest.marks ? student : highest
        )
      : undefined;
  }
}
