import {
  cancelBooking as removeBooking,
  createBookingRecord,
  getBookings,
} from "../services/bookingService";
import { findPassengerById, getPassengers } from "../services/passengerService";
import { ask } from "./input";
import { askForFlight, askForSeatClass } from "./prompts";

export async function createBooking(): Promise<void> {
  if (getPassengers().length === 0) {
    console.log("Register a passenger before creating a booking.");
    return;
  }

  const flight = await askForFlight();
  if (!flight) {
    return;
  }

  const passengerId = Number((await ask("Passenger ID: ")).trim());
  const passenger = findPassengerById(passengerId);
  if (!passenger) {
    console.log("Passenger not found.");
    return;
  }

  const seatClass = await askForSeatClass();
  if (!seatClass) {
    return;
  }

  const booking = createBookingRecord(passenger, flight, seatClass);
  console.log(`Booking ${booking.bookingId} created.`);
}

export function showBookingDetails(): void {
  const bookings = getBookings();
  if (bookings.length === 0) {
    console.log("No bookings found.");
    return;
  }

  console.log("\nBooking details:");
  bookings.forEach((booking) => booking.getBookingDetails());
}

export async function cancelBooking(): Promise<void> {
  const bookingId = await ask("Booking ID to cancel: ");
  const cancelledBooking = removeBooking(bookingId);

  if (!cancelledBooking) {
    console.log("Booking not found.");
    return;
  }

  console.log(`Booking ${cancelledBooking.bookingId} cancelled.`);
}
