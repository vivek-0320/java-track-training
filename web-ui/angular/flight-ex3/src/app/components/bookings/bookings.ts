import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { FlightBooking, FlightService } from '../../services/flight.service';

@Component({
  imports: [RouterLink],
  selector: 'app-bookings',
  styleUrl: './bookings.css',
  templateUrl: './bookings.html',
})
export class Bookings {
  bookings: FlightBooking[];

  constructor(flightService: FlightService) {
    this.bookings = flightService.getBookings();
  }
}
