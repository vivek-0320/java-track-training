import { Component, inject } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { Booking, FlightService } from '../../services/flight';
import { ValidationService } from '../../services/validation';

@Component({
  imports: [FormsModule],
  selector: 'app-check-in',
  styleUrl: './check-in.css',
  templateUrl: './check-in.html',
})
export class CheckIn {
  flightService = inject(FlightService);
  validation = inject(ValidationService);

  reference = '';
  message = '';
  error = false;
  booking?: Booking;

  submit(form: NgForm): void {
    if (form.invalid) {
      return;
    }
    const existing = this.flightService.getBookingByReference(this.reference);
    if (!existing) {
      this.booking = undefined;
      this.error = true;
      this.message = 'We could not find a booking with that reference.';
      return;
    }
    const alreadyCheckedIn = existing?.checkedIn ?? false;
    const booking = this.flightService.checkIn(this.reference);
    if (!booking) {
      this.booking = undefined;
      this.error = true;
      this.message = 'We could not find a booking with that reference.';
      return;
    }

    this.booking = booking;
    this.error = false;
    this.message = alreadyCheckedIn
      ? 'You are already checked in.'
      : 'Check-in complete. Have a great flight!';
  }
}
