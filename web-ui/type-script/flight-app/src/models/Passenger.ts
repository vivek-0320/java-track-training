export type PassengerType = "Child" | "Adult" | "Senior"

export interface Passenger {
    id: number
    name: string
    age: number
    email: string
    passengerType: PassengerType
    passportNumber?: string
}

export interface ContactDetails {
    phone: number
    email: string
}

export interface RegisteredPassenger extends Passenger {
    frequentFlyerNumber?: string
}