import { SeatClass } from "../models/bookingTypes";
import type { Flight } from "../models/flight";
import { findFlightByNumber } from "../services/flightService";
import { ask } from "./input";

const seatClasses: SeatClass[] = [
  SeatClass.Economy,
  SeatClass.Business,
  SeatClass.FirstClass,
];

export async function askForFlight(): Promise<Flight | undefined> {
  const flightNumber = await ask("Flight number: ");
  const flight = findFlightByNumber(flightNumber);

  if (!flight) {
    console.log("Flight not found.");
  }

  return flight;
}

export async function askForSeatClass(): Promise<SeatClass | undefined> {
  const input = (await ask("Seat class (Economy, Business, First Class): "))
    .trim()
    .toLowerCase();
  const normalizedInput = input === "first" ? SeatClass.FirstClass.toLowerCase() : input;
  const seatClass = seatClasses.find(
    (availableClass) => availableClass.toLowerCase() === normalizedInput,
  );

  if (!seatClass) {
    console.log("Invalid seat class.");
  }

  return seatClass;
}
