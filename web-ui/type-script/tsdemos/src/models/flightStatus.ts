export enum FlightStatus {
  Scheduled = "Scheduled",
  Boarding = "Boarding",
  Departed = "Departed",
  Cancelled = "Cancelled",
}

export type FlightResults =
  | { success: true; flightNumber: string }
  | { success: false; message: string };

export function displayFlightResults(result: FlightResults): void {
  if (result.success) {
    console.log("Flight Found ", result.flightNumber);
  } else {
    console.log("Error ", result.message);
  }
}
