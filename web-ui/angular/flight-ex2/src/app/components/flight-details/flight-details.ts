import { Component, DestroyRef, inject } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { Flight, FlightService } from '../../services/flight';

@Component({
  imports: [RouterLink],
  selector: 'app-flight-details',
  styleUrl: './flight-details.css',
  templateUrl: './flight-details.html',
})
export class FlightDetails {
  route = inject(ActivatedRoute);
  flightService = inject(FlightService);
  router = inject(Router);
  destroyRef = inject(DestroyRef);

  flight?: Flight;
  flightId = '';
  travelClass = 'Economy';
  passengers = 1;
  bookingError = '';

  constructor() {
    this.route.paramMap.pipe(takeUntilDestroyed(this.destroyRef)).subscribe((params) => {
      this.flightId = params.get('id') ?? '';
      const id = Number(this.flightId);
      this.flight = Number.isInteger(id) ? this.flightService.getFlightById(id) : undefined;
    });

    this.route.queryParamMap.pipe(takeUntilDestroyed(this.destroyRef)).subscribe((params) => {
      this.travelClass = params.get('class') || 'Economy';
      const passengers = Number(params.get('passengers') ?? 1);
      this.passengers = Number.isInteger(passengers) && passengers > 0 ? passengers : 1;
    });
  }

  bookFlight(): void {
    if (!this.flight || this.passengers > this.flight.availableSeats) {
      this.bookingError = 'There are not enough seats available for that passenger count.';
      return;
    }

    this.flightService.bookFlight(this.flight, this.travelClass, this.passengers);
    void this.router.navigate(['/dashboard/my-bookings']);
  }
}
