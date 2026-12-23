import { readFile, writeFile } from "node:fs/promises";
import { fileURLToPath } from "node:url";

const HISTORY_FILE = fileURLToPath(new URL("./history.json", import.meta.url));

function createEmptyData() {
  return { searches: [], favourites: [] };
}

async function readData() {
  let content;

  try {
    content = await readFile(HISTORY_FILE, "utf8");
  } catch (error) {
    if (error.code === "ENOENT") {
      return createEmptyData();
    }
    throw new Error(`Unable to read search history: ${error.message}`);
  }

  let data;
  try {
    data = JSON.parse(content);
  } catch {
    throw new Error(
      "Search history file contains invalid JSON. Fix or remove history.json and try again."
    );
  }

  if (!data || typeof data !== "object" || Array.isArray(data)) {
    throw new Error("Search history file must contain a JSON object.");
  }

  return {
    searches: Array.isArray(data.searches) ? data.searches : [],
    favourites: Array.isArray(data.favourites) ? data.favourites : [],
  };
}

async function saveData(data) {
  try {
    await writeFile(HISTORY_FILE, `${JSON.stringify(data, null, 2)}\n`, "utf8");
  } catch (error) {
    throw new Error(`Unable to save search history: ${error.message}`);
  }
}

export async function addSearch(city) {
  const name = String(city || "").trim();
  if (!name) {
    throw new Error("City name cannot be empty.");
  }

  const data = await readData();
  data.searches.push(name);
  await saveData(data);
  return data.searches;
}

export async function getSearches() {
  const data = await readData();
  return [...data.searches];
}

export async function getFavourites() {
  const data = await readData();
  return [...data.favourites];
}

export async function addFavourite(city) {
  const name = String(city || "").trim();
  if (!name) {
    throw new Error("City name cannot be empty.");
  }

  const data = await readData();
  const exists = data.favourites.some(
    (item) => item.toLowerCase() === name.toLowerCase()
  );

  if (exists) {
    return { added: false, favourites: [...data.favourites] };
  }

  data.favourites.push(name);
  await saveData(data);
  return { added: true, favourites: [...data.favourites] };
}

export async function removeFavourite(city) {
  const name = String(city || "").trim();
  if (!name) {
    throw new Error("City name cannot be empty.");
  }

  const data = await readData();
  const favourites = data.favourites.filter(
    (item) => item.toLowerCase() !== name.toLowerCase()
  );

  if (favourites.length === data.favourites.length) {
    return { removed: false, favourites };
  }

  data.favourites = favourites;
  await saveData(data);
  return { removed: true, favourites };
}
