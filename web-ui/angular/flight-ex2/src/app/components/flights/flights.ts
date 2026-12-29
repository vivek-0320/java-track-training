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
  route = inject(ActivatedRoute);
  router = inject(Router);
  flightService = inject(FlightService);
  destroyRef = inject(DestroyRef);

  flights = this.flightService.getFlights();
  filteredFlights: Flight[] = this.flights;
  source = '';
  destination = '';
  travelClass = 'All';
  passengers = 1;

  constructor() {
    this.route.queryParamMap.pipe(takeUntilDestroyed(this.destroyRef)).subscribe((params) => {
      this.source = params.get('source') ?? '';
      this.destination = params.get('destination') ?? '';
      this.travelClass = params.get('class') ?? 'All';
      const passengers = Number(params.get('passengers') ?? 1);
      this.passengers = Number.isInteger(passengers) && passengers > 0 ? passengers : 1;
      this.filterFlights();
    });
  }

  searchFlights(): void {
    void this.router.navigate([], {
      relativeTo: this.route,
      queryParams: {
        source: this.source.trim() || null,
        destination: this.destination.trim() || null,
        class: this.travelClass,
        passengers: this.passengers,
      },
    });
  }

  clearSearch(): void {
    this.source = '';
    this.destination = '';
    this.travelClass = 'All';
    this.passengers = 1;
    void this.router.navigate([], {
      relativeTo: this.route,
      queryParams: { source: null, destination: null, class: null, passengers: null },
    });
  }

  filterFlights(): void {
    const flights = this.flightService.getFlightsBySourceAndDestination(
      this.source,
      this.destination,
    );
    this.filteredFlights =
      this.travelClass.toLowerCase() === 'all'
        ? flights
        : flights.filter(
            (flight) => flight.class.toLowerCase() === this.travelClass.toLowerCase(),
          );
  }
}
