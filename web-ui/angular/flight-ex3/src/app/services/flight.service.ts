import { Injectable } from '@angular/core';

export interface Flight {
  id: number;
  airline: string;
  code: string;
  source: string;
  destination: string;
  price: number;
  seats: number;
}

export interface FlightBooking {
  id: number;
  flightId: number;
  airline: string;
  code: string;
  source: string;
  destination: string;
  price: number;
  passengers: number;
  totalPrice: number;
}

@Injectable({ providedIn: 'root' })
export class FlightService {
  bookings: FlightBooking[] = [];
  flights: Flight[] = [
    {
      id: 101,
      airline: 'Air India',
      code: 'AI101',
      source: 'Pune',
      destination: 'Delhi',
      price: 5500,
      seats: 10,
    },
    {
      id: 102,
      airline: 'IndiGo',
      code: '6E102',
      source: 'Mumbai',
      destination: 'Bangalore',
      price: 4500,
      seats: 0,
    },
    {
      id: 103,
      airline: 'Akasa Air',
      code: 'QP103',
      source: 'Delhi',
      destination: 'Pune',
      price: 5000,
      seats: 5,
    },
  ];
  nextBookingId = 1;

  getFlights(): Flight[] {
    return [...this.flights];
  }

  getFlightById(id: number): Flight | undefined {
    return this.flights.find(flight => flight.id === id);
  }

  getBookings(): FlightBooking[] {
    return [...this.bookings];
  }

  getBookingById(id: number): FlightBooking | undefined {
    return this.bookings.find(booking => booking.id === id);
  }

  getLatestBookingForFlight(flightId: number): FlightBooking | undefined {
    return [...this.bookings].reverse().find(booking => booking.flightId === flightId);
  }

  confirmBooking(flightId: number, passengers: number): FlightBooking | undefined {
    const flight = this.getFlightById(flightId);

    if (!flight || !Number.isInteger(passengers) || passengers < 1 || flight.seats < passengers) {
      return undefined;
    }

    flight.seats -= passengers;

    const booking: FlightBooking = {
      id: this.nextBookingId,
      flightId: flight.id,
      airline: flight.airline,
      code: flight.code,
      source: flight.source,
      destination: flight.destination,
      price: flight.price,
      passengers,
      totalPrice: flight.price * passengers,
    };

    this.nextBookingId += 1;
    this.bookings.push(booking);
    return booking;
  }

  getFlightsBySourceAndDestination(source: string, destination: string): Flight[] {
    const normalizedSource = source.trim().toLowerCase();
    const normalizedDestination = destination.trim().toLowerCase();
    return this.flights.filter((flight) =>
      (!normalizedSource || flight.source.toLowerCase() === normalizedSource) &&
      (!normalizedDestination || flight.destination.toLowerCase() === normalizedDestination),
    );
  }
}
