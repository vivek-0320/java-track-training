import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { Flight, FlightService } from '../../services/flight.service';

@Component({
  imports: [FormsModule, RouterLink],
  selector: 'app-flights',
  styleUrl: './flights.css',
  templateUrl: './flights.html',
})
export class Flights {
  flightService: FlightService;
  flights: Flight[];
  filteredFlights: Flight[];
  source = '';
  destination = '';
  passengers = 1;

  constructor(
    route: ActivatedRoute,
    public router: Router,
    flightService: FlightService,
  ) {
    this.flightService = flightService;
    this.flights = flightService.getFlights();
    this.filteredFlights = this.flights;
    route.queryParamMap.subscribe((params) => {
      this.source = params.get('source') || '';
      this.destination = params.get('destination') || '';
      this.passengers = Math.max(1, Number(params.get('passengers')) || 1);
      this.filterFlights();
    });
  }

  searchFlights(): void {
    this.router.navigate(['/flights'], {
      queryParams: {
        source: this.source.trim() || null,
        destination: this.destination.trim() || null,
        passengers: this.passengers,
      },
    });
  }

  clearSearch(): void {
    this.source = '';
    this.destination = '';
    this.passengers = 1;
    this.filteredFlights = this.flights;
    this.router.navigate(['/flights']);
  }

  filterFlights(): void {
    this.filteredFlights = this.flightService.getFlightsBySourceAndDestination(
      this.source,
      this.destination,
    );
  }
}
