import { Booking } from "../bookings";
import type { SeatClass } from "../models/bookingTypes";
import type { Flight } from "../models/flight";
import type { Passenger } from "../models/passenger";

const bookings: Booking[] = [];
let nextBookingNumber = 1;

export function createBookingRecord(
  passenger: Passenger,
  flight: Flight,
  seatClass: SeatClass,
): Booking {
  const bookingId = `BK${String(nextBookingNumber).padStart(4, "0")}`;
  nextBookingNumber += 1;

  const booking = new Booking(bookingId, passenger, flight, seatClass);
  bookings.push(booking);
  return booking;
}

export function getBookings(): readonly Booking[] {
  return bookings;
}

export function cancelBooking(bookingId: string): Booking | undefined {
  const normalizedId = bookingId.trim().toLowerCase();
  const bookingIndex = bookings.findIndex(
    (booking) => booking.bookingId.toLowerCase() === normalizedId,
  );

  if (bookingIndex === -1) {
    return undefined;
  }

  return bookings.splice(bookingIndex, 1)[0];
}
