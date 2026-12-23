import type { Passenger } from "./passenger";

export enum SeatClass {
  Economy = "Economy",
  Business = "Business",
  FirstClass = "First Class",
}

export interface FareBreakdown {
  baseFare: number;
  seatClass: SeatClass;
  fareBeforeFee: number;
  convenienceFee: number;
  totalFare: number;
}

export type PaymentMethod = "UPI" | "CreditCard" | "DebitCard";

export type PassengerBooking = Passenger & {
  bookingId: string;
  seatNumber: string;
  seatClass: SeatClass;
};
