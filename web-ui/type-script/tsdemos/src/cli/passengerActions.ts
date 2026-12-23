import type {
  NewPassenger,
  PassengerType,
  PassengerUpdate,
  RegisteredPassenger,
} from "../models/passenger";
import {
  addPassenger,
  findPassengerById,
  getPassengers,
  updatePassenger,
} from "../services/passengerService";
import { ask } from "./input";

function getPassengerType(age: number): PassengerType {
  if (age < 18) {
    return "Child";
  }

  return age >= 60 ? "Senior" : "Adult";
}

async function askForAge(currentAge?: number): Promise<number> {
  while (true) {
    const prompt = currentAge === undefined ? "Age (0-120): " : `Age [${currentAge}] (0-120): `;
    const input = (await ask(prompt)).trim();
    if (input === "" && currentAge !== undefined) {
      return currentAge;
    }

    const age = Number(input);

    if (input !== "" && Number.isInteger(age) && age >= 0 && age <= 120) {
      return age;
    }

    console.log("Enter a whole number between 0 and 120.");
  }
}

export async function registerPassengers(): Promise<void> {
  let registerAnother = true;

  while (registerAnother) {
    const name = (await ask("Passenger name: ")).trim();
    if (!name) {
      console.log("Name is required.");
      continue;
    }

    const email = (await ask("Email: ")).trim();
    if (!email) {
      console.log("Email is required.");
      continue;
    }

    const age = await askForAge();
    const passportNumber = (await ask("Passport number (optional): ")).trim();
    const passenger: NewPassenger = {
      name,
      age,
      email,
      passengerType: getPassengerType(age),
      ...(passportNumber ? { passportNumber } : {}),
    };

    const registeredPassenger = addPassenger(passenger);
    console.log(
      `Registered ${registeredPassenger.name} (ID: ${registeredPassenger.passengerId}).`,
    );
    registerAnother = (await ask("Register another passenger? (y/n): "))
      .trim()
      .toLowerCase() === "y";
  }
}

export async function updatePassengerInformation(): Promise<void> {
  const passengerId = Number((await ask("Passenger ID to update: ")).trim());
  if (!Number.isInteger(passengerId)) {
    console.log("Enter a valid passenger ID.");
    return;
  }

  const passenger = findPassengerById(passengerId);
  if (!passenger) {
    console.log("Passenger not found.");
    return;
  }

  console.log("Leave a field blank to keep its current value. Enter '-' to clear passport number.");
  const name = (await ask(`Name [${passenger.name}]: `)).trim();
  const email = (await ask(`Email [${passenger.email}]: `)).trim();
  const age = await askForAge(passenger.age);
  const passportNumber = (await ask(
    `Passport number [${passenger.passportNumber ?? "not provided"}]: `,
  )).trim();

  const updates: PassengerUpdate = {};
  if (name) {
    updates.name = name;
  }
  if (email) {
    updates.email = email;
  }
  if (age !== passenger.age) {
    updates.age = age;
    updates.passengerType = getPassengerType(age);
  }
  if (passportNumber === "-") {
    updates.passportNumber = undefined;
  } else if (passportNumber) {
    updates.passportNumber = passportNumber;
  }

  if (Object.keys(updates).length === 0) {
    console.log("No passenger information changed.");
    return;
  }

  const updatedPassenger = updatePassenger(passengerId, updates);
  if (!updatedPassenger) {
    console.log("Passenger not found.");
    return;
  }

  console.log(`Updated passenger ${updatedPassenger.name} (ID: ${updatedPassenger.passengerId}).`);
}
