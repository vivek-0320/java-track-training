import { Injectable } from '@angular/core';

export interface Flight {
  id: number;
  airline: string;
  flightNo: string;
  source: string;
  destination: string;
  class: string;
  price: number;
  availableSeats: number;
}

export interface Booking {
  reference: string;
  flight: Flight;
  travelClass: string;
  passengers: number;
  totalPrice: number;
  checkedIn: boolean;
}

@Injectable({ providedIn: 'root' })
export class FlightService {
  flights: Flight[] = [
  {
    id: 201,
    airline: 'Air India',
    flightNo: 'AI202',
    source: 'Pune',
    destination: 'Delhi',
    class: 'Economy',
    price: 5500,
    availableSeats: 25
  },
  {
    id: 202,
    airline: 'IndiGo',
    flightNo: '6E301',
    source: 'Mumbai',
    destination: 'Bangalore',
    class: 'Business',
    price: 9500,
    availableSeats: 18
  },
  {
    id: 203,
    airline: 'Akasa Air',
    flightNo: 'QP401',
    source: 'Delhi',
    destination: 'Pune',
    class: 'Economy',
    price: 5000,
    availableSeats: 12
  }
];
  bookings: Booking[] = this.loadBookings();
  bookingSequence = 0;


  getFlights(): Flight[] {
    return [...this.flights];
  }

  getBookings(): Booking[] {
    return [...this.bookings];
  }

  getBookingByReference(reference: string): Booking | undefined {
    return this.bookings.find(
      (booking) => booking.reference.toLowerCase() === reference.trim().toLowerCase(),
    );
  }

  bookFlight(flight: Flight, travelClass: string, passengers: number): Booking {
    if (!Number.isInteger(passengers) || passengers < 1 || passengers > flight.availableSeats) {
      throw new RangeError('Passenger count must be between 1 and the available seat count.');
    }

    const booking: Booking = {
      reference: `TAP-${Date.now().toString(36).toUpperCase()}-${++this.bookingSequence}`,
      flight,
      travelClass,
      passengers,
      totalPrice: flight.price * passengers,
      checkedIn: false,
    };
    this.bookings.push(booking);
    this.saveBookings();
    return booking;
  }

  checkIn(reference: string): Booking | undefined {
    const booking = this.getBookingByReference(reference);
    if (booking) {
      booking.checkedIn = true;
      this.saveBookings();
    }
    return booking;
  }

  loadBookings(): Booking[] {
    const savedBookings = sessionStorage.getItem('flight-bookings');
    if (savedBookings) {
      const bookings = JSON.parse(savedBookings);
      if (Array.isArray(bookings)) {
        return bookings;
      }
    }

    return this.flights
      .filter((flight) => flight.id === 201)
      .map((flight) => ({
        reference: 'TAP-DEMO201',
        flight,
        travelClass: 'Economy',
        passengers: 2,
        totalPrice: flight.price * 2,
        checkedIn: false,
      }));
  }

  saveBookings(): void {
    sessionStorage.setItem('flight-bookings', JSON.stringify(this.bookings));
  }

  getFlightById(id: number): Flight | undefined {
    return this.flights.find(flight => flight.id === id);
  }

  getFlightsBySourceAndDestination(source: string, destination: string): Flight[] {
    const normalizedSource = source.trim().toLocaleLowerCase();
    const normalizedDestination = destination.trim().toLocaleLowerCase();
    return this.flights.filter((flight) =>
      (!normalizedSource || flight.source.toLocaleLowerCase() === normalizedSource) &&
      (!normalizedDestination || flight.destination.toLocaleLowerCase() === normalizedDestination)
    );
  }

  getFlightsByClass(flightClass: string): Flight[] {
    const normalizedClass = flightClass.trim().toLocaleLowerCase();
    return this.flights.filter((flight) =>
      (!normalizedClass || flight.class.toLocaleLowerCase() === normalizedClass)
    );
  }
}
