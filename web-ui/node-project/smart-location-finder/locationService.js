import "dotenv/config";

const IPINFO_URL = "https://ipinfo.io/json";
const GEOCODING_URL = "https://geocoding-api.open-meteo.com/v1/search";

function ensureJsonResponse(response) {
  if (!response.ok) {
    throw new Error(`API request failed with status ${response.status}`);
  }
  return response;
}

function parseCoordinates(location) {
  if (!location.loc || typeof location.loc !== "string") {
    return null;
  }

  const parts = location.loc.split(",");
  if (parts.length !== 2) {
    return null;
  }

  const latitude = Number(parts[0]);
  const longitude = Number(parts[1]);
  if (!Number.isFinite(latitude) || !Number.isFinite(longitude)) {
    return null;
  }

  return { latitude, longitude };
}

export async function detectCurrentLocation() {
  const token = process.env.IPINFO_TOKEN?.trim();
  const url = token ? `${IPINFO_URL}?token=${encodeURIComponent(token)}` : IPINFO_URL;

  let response;
  try {
    response = await fetch(url, {
      headers: { Accept: "application/json" },
    });
  } catch (error) {
    throw new Error("Network failure while detecting your location.");
  }

  ensureJsonResponse(response);

  let data;
  try {
    data = await response.json();
  } catch {
    throw new Error("Invalid response received from the location service.");
  }

  if (!data || data.error || !data.city) {
    throw new Error(
      data?.error?.message || "The location service did not return valid location details."
    );
  }

  return {
    city: data.city,
    region: data.region || "N/A",
    country: data.country || "N/A",
    postal: data.postal || "N/A",
    timezone: data.timezone || "N/A",
    coordinates: parseCoordinates(data),
  };
}

export async function searchCity(cityName) {
  const city = String(cityName || "").trim();
  if (!city) {
    throw new Error("City name cannot be empty.");
  }

  const url = new URL(GEOCODING_URL);
  url.searchParams.set("name", city);
  url.searchParams.set("count", "1");
  url.searchParams.set("language", "en");
  url.searchParams.set("format", "json");

  let response;
  try {
    response = await fetch(url);
  } catch {
    throw new Error("Network failure while searching for the city.");
  }

  ensureJsonResponse(response);

  let data;
  try {
    data = await response.json();
  } catch {
    throw new Error("Invalid response received from the geocoding service.");
  }

  if (!Array.isArray(data.results) || data.results.length === 0) {
    throw new Error(`No location found for "${city}".`);
  }

  const result = data.results[0];
  return {
    city: result.name || city,
    region: result.admin1 || "N/A",
    country: result.country || "N/A",
    timezone: result.timezone || "N/A",
    coordinates: {
      latitude: result.latitude,
      longitude: result.longitude,
    },
  };
}
