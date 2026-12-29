import { TestBed } from '@angular/core/testing';
import { FlightService } from './flight';

describe('FlightService', () => {
  let flightService: FlightService;

  beforeEach(() => {
    sessionStorage.removeItem('flight-bookings');
    TestBed.configureTestingModule({});
    flightService = TestBed.inject(FlightService);
  });

  it('keeps bookings after the service is recreated', () => {
    const flight = flightService.getFlightById(202);
    expect(flight).toBeDefined();
    if (!flight) {
      return;
    }

    const booking = flightService.bookFlight(flight, 'Business', 1);
    const restoredService = new FlightService();

    expect(restoredService.getBookingByReference(booking.reference)).toBeDefined();
  });

  it('includes a sample booking for the bookings and check-in pages', () => {
    expect(flightService.getBookingByReference('TAP-DEMO201')?.flight.id).toBe(201);
    expect(flightService.getBookingByReference('TAP-DEMO201')?.checkedIn).toBe(false);
  });

  it('creates reservations that can be checked in by booking reference', () => {
    const flight = flightService.getFlightById(201);
    expect(flight).toBeDefined();
    if (!flight) {
      return;
    }

    const booking = flightService.bookFlight(flight, 'Business', 2);

    expect(booking.totalPrice).toBe(11000);
    expect(flightService.checkIn(booking.reference)?.checkedIn).toBe(true);
  });

  it('rejects passenger counts outside available seats', () => {
    const flight = flightService.getFlightById(201);
    expect(flight).toBeDefined();
    if (!flight) {
      return;
    }

    expect(() => flightService.bookFlight(flight, 'Economy', flight.availableSeats + 1))
      .toThrowError(RangeError);
  });
});
