import { createInterface } from "node:readline/promises";
import { stdin, stdout } from "node:process";
import { displayLocation, getLocation, searchCity } from "./cityInfo.js";
import {
  addFavourite,
  addSearch,
  getFavourites,
  getSearches,
  removeFavourite,
} from "./history.js";

function printHeader() {
  console.log("\n==================================");
  console.log("       SMART LOCATION FINDER");
  console.log("==================================");
}

function printMainMenu() {
  console.log("\n1. Detect My Current Location");
  console.log("2. Enter City Manually");
  console.log("3. View Search History");
  console.log("4. Manage Favourite Cities");
  console.log("5. Exit");
}

async function detectCurrentLocation() {
  console.log("\nDetecting your location...");
  const location = await getLocation();
  displayLocation(location);
  await addSearch(location.city);
}

async function searchForCity(rl) {
  const city = (await rl.question("\nEnter city name: ")).trim();
  if (!city) {
    console.error("\nError: City name cannot be empty.");
    return;
  }

  console.log("\nSearching location...");
  const location = await searchCity(city);
  displayLocation(location);
  await addSearch(location.city);
}

async function printSearchHistory() {
  const searches = await getSearches();
  const uniqueCount = new Set(searches.map((city) => city.toLowerCase())).size;

  console.log("\n========= SEARCH HISTORY =========");
  if (searches.length === 0) {
    console.log("No searches yet.");
  } else {
    searches.forEach((city, index) => {
      console.log(`${index + 1}. ${city}`);
    });
  }
  console.log(`\nTotal Searches: ${searches.length}`);
  console.log(`Unique Cities : ${uniqueCount}`);
}

async function printFavourites() {
  const favourites = await getFavourites();

  console.log("\n========= FAVOURITE CITIES =========");
  if (favourites.length === 0) {
    console.log("No favourite cities saved.");
  } else {
    favourites.forEach((city, index) => {
      console.log(`${index + 1}. ${city}`);
    });
  }
}

async function manageFavourites(rl) {
  let managing = true;

  while (managing) {
    console.log("\n========= FAVOURITES =========");
    console.log("1. View Favourite Cities");
    console.log("2. Add a Favourite City");
    console.log("3. Remove a Favourite City");
    console.log("4. Back to Main Menu");

    const choice = (await rl.question("\nEnter your choice: ")).trim();

    if (choice === "1") {
      await printFavourites();
    } else if (choice === "2") {
      const city = (await rl.question("\nCity to add: ")).trim();
      if (!city) {
        console.error("\nError: City name cannot be empty.");
        continue;
      }

      const result = await addFavourite(city);
      console.log(
        result.added
          ? `${city} added to favourites.`
          : `${city} is already in favourites.`
      );
    } else if (choice === "3") {
      const city = (await rl.question("\nCity to remove: ")).trim();
      if (!city) {
        console.error("\nError: City name cannot be empty.");
        continue;
      }

      const result = await removeFavourite(city);
      console.log(
        result.removed
          ? `${city} removed from favourites.`
          : `${city} was not in favourites.`
      );
    } else if (choice === "4") {
      managing = false;
    } else {
      console.error("\nError: Enter 1, 2, 3, or 4.");
    }
  }
}

async function runSafely(operation) {
  try {
    await operation();
  } catch (error) {
    console.error(`\nError: ${error.message}`);
  }
}

export async function runMenu() {
  const rl = createInterface({ input: stdin, output: stdout });
  let running = true;

  try {
    while (running) {
      printHeader();
      printMainMenu();
      const choice = (await rl.question("\nEnter your choice: ")).trim();

      if (choice === "1") {
        await runSafely(detectCurrentLocation);
      } else if (choice === "2") {
        await runSafely(() => searchForCity(rl));
      } else if (choice === "3") {
        await runSafely(printSearchHistory);
      } else if (choice === "4") {
        await runSafely(() => manageFavourites(rl));
      } else if (choice === "5") {
        console.log("\nThank you for using Smart Location Finder.");
        running = false;
      } else {
        console.error("\nError: Enter 1, 2, 3, 4, or 5.");
      }
    }
  } finally {
    rl.close();
  }
}
