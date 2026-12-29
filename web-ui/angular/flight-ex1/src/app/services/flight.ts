import { Injectable } from '@angular/core';

export interface Flight {
  id: number;
  airline: string;
  source: string;
  destination: string;
  price: number;
}

@Injectable({ providedIn: 'root' })
export class FlightService {
  private readonly flights: Flight[] = [
    {
      id: 101,
      airline: 'Air India',
      source: 'Pune',
      destination: 'Delhi',
      price: 5500
    },
    {
      id: 102,
      airline: 'IndiGo',
      source: 'Mumbai',
      destination: 'Bangalore',
      price: 4500
    },
    {
      id: 103,
      airline: 'Vistara',
      source: 'Delhi',
      destination: 'Pune',
      price: 6500
    }
  ];

  getFlights(): Flight[] {
    return [...this.flights];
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
}
