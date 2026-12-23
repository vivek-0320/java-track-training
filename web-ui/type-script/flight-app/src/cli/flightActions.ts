import type { Flight } from "../models/Flight.js"
import { getFlights } from "../services/flightAPI.js"
import { ask } from "./input.js"

export function printFlights(flights: Flight[]): void {
    if (flights.length === 0) {
        console.log("No flights found.")
        return
    }

    console.log("\nAvailable flights:")
    flights.forEach((flight) => {
        console.log(
            `${flight.flightNumber} | ${flight.airline} | ${flight.source} -> ${flight.destination} | Rs.${flight.price} | Seats: ${flight.seats}`
        )
    })
}

export async function searchFlights(sourceInput?: string, destinationInput?: string): Promise<void> {
    const response = await getFlights()
    if (!response.success) {
        console.log(response.message)
        return
    }

    const source = sourceInput ?? await ask("Source: ")
    if (source === null) {
        return
    }

    const destination = destinationInput ?? await ask("Destination: ")
    if (destination === null) {
        return
    }

    const matches = response.data.filter((flight) =>
        flight.source.toLowerCase() === source.trim().toLowerCase()
        && flight.destination.toLowerCase() === destination.trim().toLowerCase()
    )

    printFlights(matches)
}

export async function showAllFlights(): Promise<void> {
    const response = await getFlights()
    if (!response.success) {
        console.log(response.message)
        return
    }

    printFlights(response.data)
}
