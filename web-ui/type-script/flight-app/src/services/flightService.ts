import type { Passenger } from "../models/Passenger.js"

export function getData<T>(data: T): T {
    return data
}

export interface ApiResponse<T> {
    success: boolean
    message: string
    data: T
}

export type NewPassenger = Omit<Passenger, "id">
export type PassengerSummary = Pick<Passenger, "name" | "email">
export type PassengerUpdate = Partial<Passenger>