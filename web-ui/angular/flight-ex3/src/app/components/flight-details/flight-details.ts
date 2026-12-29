import { Component } from '@angular/core';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { Flight, FlightService } from '../../services/flight.service';

@Component({
  imports: [RouterLink],
  selector: 'app-flight-details',
  styleUrl: './flight-details.css',
  templateUrl: './flight-details.html',
})
export class FlightDetails {
  flightService: FlightService;
  router: Router;
  flight?: Flight;
  flightId = '';
  passengers = 1;
  bookingError = '';
  bookingInProgress = false;

  constructor(route: ActivatedRoute, flightService: FlightService, router: Router) {
    this.flightService = flightService;
    this.router = router;

    route.paramMap.subscribe((params) => {
      this.flightId = params.get('id') ?? '';
      const id = Number(this.flightId);
      this.flight = Number.isInteger(id) ? flightService.getFlightById(id) : undefined;
    });

    route.queryParamMap.subscribe((params) => {
      this.passengers = Math.max(1, Math.floor(Number(params.get('passengers')) || 1));
    });
  }

  confirmBooking(): void {
    if (!this.flight || this.bookingInProgress) {
      return;
    }

    this.bookingInProgress = true;
    this.bookingError = '';
    const booking = this.flightService.confirmBooking(this.flight.id, this.passengers);

    if (!booking) {
      this.bookingError = 'There are not enough seats left for this booking.';
      this.flight = this.flightService.getFlightById(this.flight.id);
      this.bookingInProgress = false;
      return;
    }

    this.router.navigate(['/booking', booking.flightId], {
      queryParams: { bookingId: booking.id },
    });
  }
}
