import { Component, inject } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { Flight, FlightService } from '../../services/flight';

@Component({
  imports: [RouterLink],
  selector: 'app-flight-details',
  styleUrl: './flight-details.css',
  templateUrl: './flight-details.html',
})
export class FlightDetails {
  private readonly route = inject(ActivatedRoute);
  private readonly flightService = inject(FlightService);

  flight?: Flight;
  flightId = '';
  travelClass = 'Economy';

  constructor() {
    this.route.paramMap.subscribe((params) => {
      this.flightId = params.get('id') ?? '';
      const id = Number(this.flightId);
      this.flight = Number.isInteger(id) ? this.flightService.getFlightById(id) : undefined;
    });

    this.route.queryParamMap.subscribe((params) => {
      this.travelClass = params.get('class') || 'Economy';
    });
  }
}
