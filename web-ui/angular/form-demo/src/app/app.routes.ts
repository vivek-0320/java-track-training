import { Routes } from '@angular/router';
import { LoginForm } from './forms/login-form/login-form';
import { ReactiveForm } from './forms/reactive-form/reactive-form';
import { TemplateForm } from './forms/template-form/template-form';
import { UserDetails } from './components/user-details/user-details';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: LoginForm },
  { path: 'template-form', component: TemplateForm },
  { path: 'reactive-form', component: ReactiveForm },
  { path: 'user-details', component: UserDetails },
  { path: '**', redirectTo: 'login' },
];
