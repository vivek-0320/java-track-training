import type { Flight } from "../models/flight";

export const flights: readonly Flight[] = [
  {
    flightNumber: "AI102",
    airline: "Air India",
    source: "Pune",
    destination: "Delhi",
    price: 5500,
    seats: 44,
  },
  {
    flightNumber: "6E202",
    airline: "Indigo",
    source: "Mumbai",
    destination: "Chennai",
    price: 4500,
    seats: 45,
  },
  {
    flightNumber: "UK303",
    airline: "Vistara",
    source: "Delhi",
    destination: "Bangalore",
    price: 6500,
    seats: 50,
  },
];

export function findFlightByNumber(flightNumber: string): Flight | undefined {
  const normalizedFlightNumber = flightNumber.trim().toLowerCase();
  return flights.find(
    (flight) => flight.flightNumber.toLowerCase() === normalizedFlightNumber,
  );
}

export function findFlightsByRoute(source: string, destination: string): Flight[] {
  const normalizedSource = source.trim().toLowerCase();
  const normalizedDestination = destination.trim().toLowerCase();

  return flights.filter(
    (flight) =>
      flight.source.toLowerCase() === normalizedSource &&
      flight.destination.toLowerCase() === normalizedDestination,
  );
}
