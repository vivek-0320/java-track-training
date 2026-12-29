import { Routes } from '@angular/router';
import { Home } from './components/home/home';
import { Flights } from './components/flights/flights';
import { FlightDetails } from './components/flight-details/flight-details';
import { NotFound } from './components/not-found/not-found';
import { About } from './components/about/about';
import { Bookings } from './components/bookings/bookings';

export const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'home', component: Home, title: 'Home' },
  { path: 'flights', component: Flights, title: 'Flights' },
  { path: 'flights/:id', component: FlightDetails, title: 'Flight details' },
  { path: 'about', component: About, title: 'About' },
  { path: 'bookings', component: Bookings, title: 'My bookings' },
  {
    path: 'booking/:id',
    loadComponent: () =>
      import('./components/booking/booking').then((component) => component.Booking),
    title: 'Booking',
  },
  { path: '**', component: NotFound, title: 'Page not found' },
];
