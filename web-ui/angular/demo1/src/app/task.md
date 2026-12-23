Angular @for – Student Exercises
# Exercise 1: Display a Student List
 
Objective: Understand basic iteration using @for.
Create an Angular component that displays a list of students.
Given data:
students: string[] = [
  'Rahul',
  'Priya',
  'Amit',
  'Sneha',
  'Karan'
];
Requirements:
Display all student names using @for.
Display each student inside an `<li>` element.
Display the total number of students.
Display a message if the student list is empty using @empty.


# Exercise 2: Display Product Details
 
Objective: Iterate through an array of objects.
Create a product listing component.
Given data:
products = [
  { id: 101, name: 'Laptop', price: 55000 },
  { id: 102, name: 'Mobile', price: 25000 },
  { id: 103, name: 'Keyboard', price: 1500 },
  { id: 104, name: 'Mouse', price: 800 },
  { id: 105, name: 'Monitor', price: 12000 }
];
Requirements:
Display product ID, name and price.
Use @for to iterate through products.
Display products in an HTML table.
Highlight products costing more than ₹20,000.

# Exercise 3: Employee Management List
 
Objective: Use @for with conditional rendering.
Given data:
employees = [
  { id: 1, name: 'Amit', department: 'IT', salary: 50000, active: true },
  { id: 2, name: 'Priya', department: 'HR', salary: 40000, active: false },
  { id: 3, name: 'Rahul', department: 'IT', salary: 65000, active: true },
  { id: 4, name: 'Sneha', department: 'Finance', salary: 45000, active: true }
];
Requirements:
Display employee details in a table.
Show Active or Inactive based on employee status.
Display only employees belonging to the IT department using @if.
Highlight inactive employees.
Display the total number of employees.

# Exercise 4: Shopping Cart
 
Objective: Combine @for, @if and calculations.
Create a shopping cart component.
Given data:
cartItems = [
  { id: 1, name: 'Laptop', price: 50000, quantity: 1 },
  { id: 2, name: 'Mouse', price: 800, quantity: 2 },
  { id: 3, name: 'Keyboard', price: 1500, quantity: 1 },
  { id: 4, name: 'Headphones', price: 2000, quantity: 2 }
];
Requirements:
Display all cart items.
Calculate the subtotal for each item.
Calculate the grand total.
Display a message if the cart is empty.
Display a discount message if the grand total exceeds ₹10,000.

# Exercise 5: Course Management Dashboard
 
Objective: Work with nested arrays and multiple @for loops.
Given data:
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
Requirements:
Display all courses.
Display course duration.
Display topics under each course.
Use nested @for loops.
Display the number of topics in each course.

# Exercise 6: Student Result Dashboard
 
Objective: Use @for, @if, $index, $first, $last and calculations.
Given data:
students = [
  { id: 1, name: 'Rahul', marks: 85 },
  { id: 2, name: 'Priya', marks: 92 },
  { id: 3, name: 'Amit', marks: 35 },
  { id: 4, name: 'Sneha', marks: 68 },
  { id: 5, name: 'Karan', marks: 28 }
];
Requirements:
Display student details in a table.
Display serial numbers using $index.
Display PASS if marks are 40 or above.
Display FAIL if marks are below 40.
Highlight the first and last student using $first and $last.
Calculate and display the class average.
Display the highest scorer.

