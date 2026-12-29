import { Component, inject } from '@angular/core';
import { RouterLink } from '@angular/router';
import { FlightService } from '../../services/flight';

@Component({
  imports: [RouterLink],
  styleUrl: './bookings.css',
  selector: 'app-bookings',
  templateUrl: './bookings.html',
})
export class Bookings {
  flightService = inject(FlightService);

  get bookings() {
    return this.flightService.getBookings();
  }
}
