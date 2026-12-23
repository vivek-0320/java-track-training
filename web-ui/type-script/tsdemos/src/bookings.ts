import { SeatClass, type FareBreakdown } from "./models/bookingTypes";
import type { Flight } from "./models/flight";
import type { Passenger } from "./models/passenger";
import { FareCalculator } from "./services/fareCalculator";

export class Booking {
  constructor(
    public readonly bookingId: string,
    public readonly passenger: Passenger,
    public readonly flight: Flight,
    public readonly seatClass: SeatClass,
  ) {}

  public calculateFare(seatClass: SeatClass = this.seatClass): FareBreakdown {
    return FareCalculator.calculate(this.flight.price, seatClass);
  }

  public getBookingDetails(): void {
    console.log(`Booking ID: ${this.bookingId}`);
    console.log(`Passenger: ${this.passenger.name} (ID: ${this.passenger.passengerId})`);
    console.log(`Flight: ${this.flight.flightNumber}`);
    console.log(`Route: ${this.flight.source} -> ${this.flight.destination}`);
    console.log(`Seat class: ${this.seatClass}`);
    const fare = this.calculateFare();
    console.log(`Base fare: Rs.${fare.baseFare}`);
    console.log(`Fare before fee: Rs.${fare.fareBeforeFee}`);
    console.log(`Convenience fee (5%): Rs.${fare.convenienceFee}`);
    console.log(`Total fare: Rs.${fare.totalFare}`);
  }
}
