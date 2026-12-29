import { Component, inject } from '@angular/core';
import { FlightService } from '../../services/flight';

@Component({
  selector: 'app-reports',
  templateUrl: './reports.html',
})
export class Reports {
  flightService = inject(FlightService);

  totalFlights = this.flightService.getFlights().length;
  totalBookings = this.flightService.getBookings().length;
}
