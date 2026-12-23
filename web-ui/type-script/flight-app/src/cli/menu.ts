import { calculateFare, showBookingDetails } from "./bookingActions.js"
import { searchFlights, showAllFlights } from "./flightActions.js"
import { ask, rl } from "./input.js"
import { showPassengerInformation } from "./passengerActions.js"

async function showMenu(): Promise<void> {
    let running = true

    while (running) {
        console.log("\n========== Star Airline System ==========")
        console.log("1. Search flights")
        console.log("2. Passenger information")
        console.log("3. Booking details")
        console.log("4. Calculate fares")
        console.log("5. View all flights")
        console.log("6. Exit")

        const choice = await ask("Choose an option: ")
        if (choice === null) {
            break
        }

        switch (choice.trim()) {
            case "1":
                await searchFlights()
                break
            case "2":
                showPassengerInformation()
                break
            case "3":
                await showBookingDetails()
                break
            case "4":
                await calculateFare()
                break
            case "5":
                await showAllFlights()
                break
            case "6":
                running = false
                break
            default:
                console.log("Invalid option.")
        }
    }
}

export async function runAirlineApp(): Promise<void> {
    try {
        await showMenu()
    } finally {
        rl.close()
    }
}
