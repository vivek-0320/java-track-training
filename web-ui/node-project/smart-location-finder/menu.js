import readline from "node:readline";
import { detectCurrentLocation, searchCity } from "./locationService.js";
import { addToHistory, getHistory } from "./history.js";

function askQuestion(rl, question) {
  return new Promise((resolve) => {
    rl.question(question, (answer) => resolve(answer));
  });
}

function printHeader() {
  console.log("\n==================================");
  console.log("       SMART LOCATION FINDER");
  console.log("==================================");
}

function printMenu() {
  console.log("\n1. Detect My Current Location");
  console.log("2. Enter City Manually");
  console.log("3. View Search History");
  console.log("4. Exit");
}

function printLocation(location) {
  console.log("\nLocation Details");
  console.log("-------------------------");
  console.log(`City       : ${location.city}`);
  console.log(`Region     : ${location.region}`);
  console.log(`Country    : ${location.country}`);
  console.log(`Postal     : ${location.postal}`);
  console.log(`Timezone   : ${location.timezone}`);

  if (location.coordinates) {
    console.log(
      `Coordinates: ${location.coordinates.latitude},${location.coordinates.longitude}`
    );
  } else {
    console.log("Coordinates: N/A");
  }
}

function printHistory(history) {
  console.log("\n========= SEARCH HISTORY =========");
  const entries = getHistory(history);

  if (entries.length === 0) {
    console.log("No searches yet.");
  } else {
    entries.forEach((city, index) => {
      console.log(`${index + 1}. ${city}`);
    });
  }

  console.log(`\nTotal Searches: ${entries.length}`);
}

async function detectLocation(history) {
  console.log("\nDetecting your location...");

  try {
    const location = await detectCurrentLocation();
    printLocation(location);
    return addToHistory(history, location.city);
  } catch (error) {
    console.error(`\nError: ${error.message}`);
    return history;
  }
}

async function searchManually(rl, history) {
  const city = (await askQuestion(rl, "\nEnter city name: ")).trim();

  if (!city) {
    console.error("\nError: City name cannot be empty.");
    return history;
  }

  console.log("\nSearching location...");

  try {
    const location = await searchCity(city);
    printLocation(location);
    return addToHistory(history, location.city);
  } catch (error) {
    console.error(`\nError: ${error.message}`);
    return history;
  }
}

export async function runMenu() {
  const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout,
  });

  let history = [];
  let running = true;

  try {
    while (running) {
      printHeader();
      printMenu();
      const choice = (await askQuestion(rl, "\nEnter your choice: ")).trim();

      if (choice === "1") {
        history = await detectLocation(history);
      } else if (choice === "2") {
        history = await searchManually(rl, history);
      } else if (choice === "3") {
        printHistory(history);
      } else if (choice === "4") {
        console.log("\nThank you for using Smart Location Finder.");
        running = false;
      } else {
        console.error("\nError: Invalid choice. Please enter 1, 2, 3, or 4.");
      }
    }
  } finally {
    rl.close();
  }
}
