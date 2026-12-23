import type { Passenger } from "./Passenger.js"

export type SeatClass = "Economy" | "Business" | "First"

export type PaymentMethod = "UPI" | "CreditCard" | "DebitCard"

export type PassengerBooking = Passenger & {
    bookingId: string
    seatNumber: string
    seatClass: SeatClass
}


