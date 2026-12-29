import { Component } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { FlightBooking, FlightService } from '../../services/flight.service';

@Component({
  imports: [RouterLink],
  selector: 'app-booking',
  styleUrl: './booking.css',
  templateUrl: './booking.html',
})
export class Booking {
  booking?: FlightBooking;

  constructor(route: ActivatedRoute, flightService: FlightService) {
    const updateBooking = (): void => {
      const flightId = Number(route.snapshot.paramMap.get('id'));
      const bookingId = Number(route.snapshot.queryParamMap.get('bookingId'));
      this.booking = Number.isInteger(bookingId) && bookingId > 0
        ? flightService.getBookingById(bookingId)
        : flightService.getLatestBookingForFlight(flightId);
    };

    route.paramMap.subscribe((params) => {
      updateBooking();
    });

    route.queryParamMap.subscribe(() => {
      updateBooking();
    });
  }
}
