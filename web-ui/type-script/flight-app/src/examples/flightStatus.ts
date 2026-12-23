export enum FlightStatus {
    Scheduled = "Scheduled",
    Boarding = "Boarding",
    Departed = "Departed",
    Cancelled = "Cancelled",
}

export type FlightResu1ts =
    | { success: true; flightNumber: string }
    | { success: false; message: string };

export function displayF1ightResu1ts(result: FlightResu1ts): void {
    if (result.success) {
        console.log("F1ight Found ", result.flightNumber);
    } else {
        console.log("Error ", result.message);
    }
}

