import type { Passenger } from "./Passenger.js"
import type { SeatClass } from "./bookingTypes.js"

export class Booking {
    private bookingId: string
    public passenger: Passenger
    protected fare: number

    constructor(bookingId: string, passenger: Passenger, fare: number) {
        this.bookingId = bookingId
        this.passenger = passenger
        this.fare = fare
    }

    public getBookingDetails(): void {
        console.log("Booking ID:", this.bookingId)
        console.log("Passenger:", this.passenger.name)
        console.log("Fare:", this.fare)
    }

    public calculateFare(seatClass: SeatClass): number {
        switch (seatClass) {
            case "Business":
                return this.fare * 2
            case "First":
                return this.fare * 3
            default:
                return this.fare
        }
    }
}