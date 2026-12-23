export type PassengerType = "Adult" | "Child" | "Senior";

export interface Passenger {
  passengerId: number;
  name: string;
  age: number;
  email: string;
  passengerType: PassengerType;
  passportNumber?: string;
}
export interface ContactDetails {
  phone: string;
  email: string;
}

export interface RegisteredPassenger extends Passenger {
  frequentFlyerNumber?: string;
}

export type NewPassenger = Omit<RegisteredPassenger, "passengerId">;

export type PassengerUpdate = Partial<
  Pick<
    RegisteredPassenger,
    "name" | "age" | "email" | "passengerType" | "passportNumber" | "frequentFlyerNumber"
  >
>;
