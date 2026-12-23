import { Booking } from "../models/Booking.js"
import type { PassengerBooking, SeatClass } from "../models/bookingTypes.js"
import { getFlights } from "../services/flightAPI.js"
import { ask } from "./input.js"
import { passenger } from "./passengerActions.js"

function isSeatClass(value: string): value is SeatClass {
    return value === "Economy" || value === "Business" || value === "First"
}

export async function showBookingDetails(): Promise<void> {
    const response = await getFlights()
    if (!response.success || response.data.length === 0) {
        console.log("Unable to load a flight for this booking.")
        return
    }

    const flight = response.data[0]
    if (!flight) {
        console.log("Unable to load a flight for this booking.")
        return
    }

    const bookingDetails: PassengerBooking = {
        ...passenger,
        bookingId: "BK3260",
        seatNumber: "1A",
        seatClass: "Business"
    }
    const booking = new Booking(bookingDetails.bookingId, passenger, flight.price)

    console.log("\nBooking details:")
    console.log(`Booking ID: ${bookingDetails.bookingId}`)
    console.log(`Passenger: ${bookingDetails.name}`)
    console.log(`Flight: ${flight.flightNumber}`)
    console.log(`Route: ${flight.source} -> ${flight.destination}`)
    console.log(`Seat: ${bookingDetails.seatNumber}`)
    console.log(`Seat class: ${bookingDetails.seatClass}`)
    console.log(`Calculated fare: Rs.${booking.calculateFare(bookingDetails.seatClass)}`)
}

export async function calculateFare(
    flightNumberInput?: string,
    seatClassInput?: string
): Promise<void> {
    const response = await getFlights()
    if (!response.success || response.data.length === 0) {
        console.log("Unable to load flight fares.")
        return
    }

    const flightNumber = flightNumberInput ?? await ask("Flight number: ")
    if (flightNumber === null) {
        return
    }

    const seatClassInputValue = seatClassInput ?? await ask("Seat class (Economy, Business, First): ")
    if (seatClassInputValue === null) {
        return
    }

    const flight = response.data.find((item) =>
        item.flightNumber.toLowerCase() === flightNumber.trim().toLowerCase()
    )
    if (!flight) {
        console.log("Flight not found.")
        return
    }

    const seatClass = seatClassInputValue.trim()
    if (!isSeatClass(seatClass)) {
        console.log("Invalid seat class.")
        return
    }

    const booking = new Booking("FARE-CALC", passenger, flight.price)
    console.log(`\nBase fare: Rs.${flight.price}`)
    console.log(`Calculated ${seatClass} fare: Rs.${booking.calculateFare(seatClass)}`)
}
