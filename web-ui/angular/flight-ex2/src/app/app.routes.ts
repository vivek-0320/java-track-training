import { Routes } from '@angular/router';
import { authGuard } from './guards/auth.guard';

export const routes: Routes = [
  {
    path: '',
    pathMatch: 'full',
    redirectTo: 'login',
  },
  {
    path: 'login',
    loadComponent: () =>
      import('./components/login/login').then((module) => module.Login),
  },
  {
    path: 'dashboard',
    canActivate: [authGuard],
    canActivateChild: [authGuard],
    loadComponent: () =>
      import('./components/dashboard/dashboard').then((module) => module.Dashboard),
    children: [
      {
        path: '',
        pathMatch: 'full',
        redirectTo: 'flights',
      },
      {
        path: 'flights',
        loadComponent: () =>
          import('./components/flights/flights').then((module) => module.Flights),
      },
      {
        path: 'my-bookings',
        loadComponent: () =>
          import('./components/bookings/bookings').then((module) => module.Bookings),
      },
      {
        path: 'check-in',
        loadComponent: () =>
          import('./components/check-in/check-in').then((module) => module.CheckIn),
      },
      {
        path: 'reports',
        loadComponent: () =>
          import('./components/reports/reports').then((module) => module.Reports),
      },
    ],
  },
  {
    path: 'flights/:id',
    loadComponent: () =>
      import('./components/flight-details/flight-details').then(
        (module) => module.FlightDetails,
      ),
  },
  {
    path: 'not-found',
    loadComponent: () =>
      import('./components/not-found/not-found').then((module) => module.NotFound),
  },
  {
    path: '**',
    redirectTo: 'not-found',
  },
];
