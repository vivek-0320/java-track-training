import "dotenv/config";

const IPINFO_URL = "https://ipinfo.io/json";
const GEOCODING_URL = "https://geocoding-api.open-meteo.com/v1/search";

function validateResponse(response, serviceName) {
  if (!response.ok) {
    throw new Error(`${serviceName} request failed with HTTP ${response.status}.`);
  }
}

async function readJson(response, serviceName) {
  try {
    return await response.json();
  } catch {
    throw new Error(`${serviceName} returned an invalid JSON response.`);
  }
}

function parseCoordinates(value) {
  if (typeof value !== "string") {
    return null;
  }

  const [latitudeText, longitudeText] = value.split(",");
  const latitude = Number(latitudeText);
  const longitude = Number(longitudeText);

  if (!Number.isFinite(latitude) || !Number.isFinite(longitude)) {
    return null;
  }

  return { latitude, longitude };
}

function formatCountry(country) {
  if (!country) {
    return "N/A";
  }

  if (!/^[a-z]{2}$/i.test(country)) {
    return country;
  }

  return (
    new Intl.DisplayNames(["en"], { type: "region" }).of(country.toUpperCase()) ||
    country
  );
}

function normalizeLocation({
  city,
  region,
  country,
  postal,
  timezone,
  coordinates,
  ip,
}) {
  return {
    city: city || "N/A",
    region: region || "N/A",
    country: formatCountry(country),
    postal: postal || "N/A",
    timezone: timezone || "N/A",
    coordinates: coordinates || null,
    ip: ip || null,
  };
}

export async function getLocation() {
  const token = process.env.IPINFO_TOKEN?.trim();
  const url = token
    ? `${IPINFO_URL}?token=${encodeURIComponent(token)}`
    : IPINFO_URL;

  let response;
  try {
    response = await fetch(url, { headers: { Accept: "application/json" } });
  } catch {
    throw new Error("Network failure while detecting your location.");
  }

  validateResponse(response, "IPinfo");
  const data = await readJson(response, "IPinfo");

  if (data?.error || !data?.city) {
    throw new Error(
      data?.error?.message || "IPinfo did not return valid location details."
    );
  }

  return normalizeLocation({
    city: data.city,
    region: data.region,
    country: data.country,
    postal: data.postal,
    timezone: data.timezone,
    coordinates: parseCoordinates(data.loc),
    ip: data.ip,
  });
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
    response = await fetch(url, { headers: { Accept: "application/json" } });
  } catch {
    throw new Error("Network failure while searching for the city.");
  }

  validateResponse(response, "Geocoding");
  const data = await readJson(response, "Geocoding");

  if (!Array.isArray(data?.results) || data.results.length === 0) {
    throw new Error(`No location found for "${city}".`);
  }

  const result = data.results[0];
  return normalizeLocation({
    city: result.name || city,
    region: result.admin1,
    country: result.country,
    timezone: result.timezone,
    coordinates: {
      latitude: result.latitude,
      longitude: result.longitude,
    },
  });
}

export function displayLocation(location) {
  console.log("\nLocation Details");
  console.log("-------------------------");
  console.log(`City       : ${location.city}`);
  console.log(`Region     : ${location.region}`);
  console.log(`Country    : ${location.country}`);
  console.log(`Postal     : ${location.postal}`);
  console.log(`Timezone   : ${location.timezone}`);
  console.log(
    `Coordinates: ${location.coordinates
      ? `${location.coordinates.latitude},${location.coordinates.longitude}`
      : "N/A"}`
  );

  if (location.ip) {
    console.log(`IP Address : ${location.ip}`);
  }
}
