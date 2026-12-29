import { Component, DestroyRef, inject } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { Flight, FlightService } from '../../services/flight';

@Component({
  imports: [FormsModule, RouterLink],
  selector: 'app-flights',
  styleUrl: './flights.css',
  templateUrl: './flights.html',
})
export class Flights {
  private readonly route = inject(ActivatedRoute);
  private readonly router = inject(Router);
  private readonly flightService = inject(FlightService);

  readonly flights = this.flightService.getFlights();
  filteredFlights: Flight[] = this.flights;
  source = '';
  destination = '';
  travelClass = this.route.snapshot.queryParamMap.get('class') || 'Economy';

  constructor() {
    this.route.queryParamMap.subscribe((params) => {
      this.source = params.get('source') ?? '';
      this.destination = params.get('destination') ?? '';
      this.filterFlights();
    });
  }

  searchFlights(): void {
    void this.router.navigate(['/flights'], {
      queryParams: {
        source: this.source.trim() || null,
        destination: this.destination.trim() || null,
      },
    });
  }

  clearSearch(): void {
    this.source = '';
    this.destination = '';
    void this.router.navigate(['/flights']);
  }

  private filterFlights(): void {
    this.filteredFlights = this.flightService.getFlightsBySourceAndDestination(
      this.source,
      this.destination,
    );
  }
}
