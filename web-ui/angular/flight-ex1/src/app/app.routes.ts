import { Routes } from '@angular/router';
import { About } from './components/about/about';
import { Bookings } from './components/bookings/bookings';
import { FlightDetails } from './components/flight-details/flight-details';
import { Flights } from './components/flights/flights';
import { Home } from './components/home/home';
import { NotFound } from './components/not-found/not-found';

export const routes: Routes = [
  { path: '', pathMatch: 'full', redirectTo: 'home' },
  { path: 'home', component: Home },
  { path: 'flights', component: Flights },
  { path: 'flights/:id', component: FlightDetails },
  { path: 'bookings', component: Bookings },
  { path: 'about', component: About },
  { path: '**', component: NotFound },
];
