import { SeatClass } from "../models/bookingTypes";
import type { Flight } from "../models/flight";
import { FareCalculator } from "../services/fareCalculator";
import { findFlightsByRoute, flights } from "../services/flightService";
import { ask } from "./input";
import { askForFlight, askForSeatClass } from "./prompts";

function printFlights(matchingFlights: readonly Flight[]): void {
  if (matchingFlights.length === 0) {
    console.log("No flights found.");
    return;
  }

  console.log("\nAvailable flights:");
  matchingFlights.forEach((flight) => {
    console.log(
      `${flight.flightNumber} | ${flight.airline} | ${flight.source} -> ${flight.destination} | Rs.${flight.price} | Seats: ${flight.seats}`,
    );
  });
}

export function showAllFlights(): void {
  printFlights(flights);
}

export async function searchFlights(): Promise<void> {
  const source = await ask("Source city: ");
  const destination = await ask("Destination city: ");
  printFlights(findFlightsByRoute(source, destination));
}

export async function calculateFare(): Promise<void> {
  const flight = await askForFlight();
  if (!flight) {
    return;
  }

  const seatClass = await askForSeatClass();
  if (!seatClass) {
    return;
  }

  const fare = FareCalculator.calculate(flight.price, seatClass);
  console.log(`\nFlight: ${flight.flightNumber}`);
  console.log(`Seat class: ${fare.seatClass}`);
  console.log(`Base fare: Rs.${fare.baseFare}`);
  console.log(`Fare before fee: Rs.${fare.fareBeforeFee}`);
  console.log(`Convenience fee (5%): Rs.${fare.convenienceFee}`);
  console.log(`Total fare: Rs.${fare.totalFare}`);
}
