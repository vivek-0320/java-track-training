import type { Flight } from "../models/Flight.js"
import type { ApiResponse } from "./flightService.js"

const flights: Flight[] = [
    {
        flightNumber: "AI202",
        airline: "Air India",
        source: "Pune",
        destination: "Delhi",
        price: 5500,
        seats: 45
    },
    {
        flightNumber: "6E101",
        airline: "Indigo",
        source: "Mumbai",
        destination: "Bangalore",
        price: 6000,
        seats: 30
    },
    {
        flightNumber: "SG303",
        airline: "SpiceJet",
        source: "Delhi",
        destination: "Pune",
        price: 5000,
        seats: 50
    }
]

export async function getFlights(): Promise<ApiResponse<Flight[]>> {
    return new Promise((resolve) => {
        setTimeout(() => {
            resolve({
                success: true,
                message: "Flights fetched successfully",
                data: flights
            })
        }, 1000)
    })
}