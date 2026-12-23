import type {
  NewPassenger,
  PassengerUpdate,
  RegisteredPassenger,
} from "../models/passenger";

const passengers: RegisteredPassenger[] = [];
let nextPassengerId = 1;

export function addPassenger(passenger: NewPassenger): RegisteredPassenger {
  const registeredPassenger: RegisteredPassenger = {
    ...passenger,
    passengerId: nextPassengerId,
  };
  nextPassengerId += 1;
  passengers.push(registeredPassenger);
  return registeredPassenger;
}

export function getPassengers(): readonly RegisteredPassenger[] {
  return passengers;
}

export function findPassengerById(passengerId: number): RegisteredPassenger | undefined {
  return passengers.find((passenger) => passenger.passengerId === passengerId);
}

export function updatePassenger(
  passengerId: number,
  updates: PassengerUpdate,
): RegisteredPassenger | undefined {
  const passenger = findPassengerById(passengerId);
  if (!passenger) {
    return undefined;
  }

  Object.assign(passenger, updates);
  return passenger;
}
