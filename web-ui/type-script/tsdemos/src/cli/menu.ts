import { cancelBooking, createBooking, showBookingDetails } from "./bookingActions";
import { calculateFare, searchFlights, showAllFlights } from "./flightActions";
import { ask, readline } from "./input";
import { registerPassengers, updatePassengerInformation } from "./passengerActions";

const menuItems = [
  { key: "1", label: "Show all flights", action: showAllFlights },
  { key: "2", label: "Search flights", action: searchFlights },
  { key: "3", label: "Register passengers", action: registerPassengers },
  { key: "4", label: "Create booking", action: createBooking },
  { key: "5", label: "Show booking details", action: showBookingDetails },
  { key: "6", label: "Calculate fare", action: calculateFare },
  { key: "7", label: "Update passenger information", action: updatePassengerInformation },
  { key: "8", label: "Cancel booking", action: cancelBooking },
];

async function showMenu(): Promise<void> {
  while (true) {
    console.log("\n===== Star Airline System =====");
    menuItems.forEach(({ key, label }) => console.log(`${key}. ${label}`));
    console.log("9. Exit");

    const choice = (await ask("Choose an option: ")).trim();
    if (choice === "9") {
      return;
    }

    const selectedItem = menuItems.find((item) => item.key === choice);
    if (!selectedItem) {
      console.log("Invalid option. Choose a number from 1 to 9.");
      continue;
    }

    await selectedItem.action();
  }
}

export async function runMenu(): Promise<void> {
  try {
    await showMenu();
  } finally {
    readline.close();
  }
}
