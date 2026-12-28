import { Routes } from '@angular/router';
import { About } from './components/about/about';
import { Contact } from './components/contact/contact';
import { Home } from './components/home/home';
import { Login } from './components/login/login';
import { NotFound } from './components/not-found/not-found';
import { Register } from './components/register/register';
import { Student } from './components/student/student';
import { StudentDetails } from './components/student-details/student-details';
import { authGuard } from './services/auth.guard';

export const routes: Routes = [
  { path: '', pathMatch: 'full', redirectTo: 'login' },
  { path: 'login', component: Login, title: 'Sign in | Student Hub' },
  { path: 'register', component: Register, title: 'Create account | Student Hub' },
  { path: 'home', component: Home, canActivate: [authGuard], title: 'Home | Student Hub' },
  { path: 'students', component: Student, canActivate: [authGuard], title: 'Students | Student Hub' },
  { path: 'student/:id', component: StudentDetails, canActivate: [authGuard], title: 'Student record | Student Hub' },
  { path: 'about', component: About, canActivate: [authGuard], title: 'About | Student Hub' },
  { path: 'contact', component: Contact, canActivate: [authGuard], title: 'Contact | Student Hub' },
  { path: '**', component: NotFound, title: 'Page not found | Student Hub' },
];
