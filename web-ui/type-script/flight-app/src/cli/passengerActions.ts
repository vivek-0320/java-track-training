import type { Passenger } from "../models/Passenger.js"

export const passenger: Passenger = {
    id: 101,
    name: "Vivek",
    age: 22,
    email: "vivek@mail.com",
    passengerType: "Adult",
    passportNumber: "PASS23PMN2209"
}

export function showPassengerInformation(): void {
    console.log("\nPassenger information:")
    console.log(`ID: ${passenger.id}`)
    console.log(`Name: ${passenger.name}`)
    console.log(`Age: ${passenger.age}`)
    console.log(`Email: ${passenger.email}`)
    console.log(`Type: ${passenger.passengerType}`)
    console.log(`Passport: ${passenger.passportNumber ?? "Not provided"}`)
}
