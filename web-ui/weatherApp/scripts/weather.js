const searchForm = document.getElementById("search-form");
const cityInput = document.getElementById("city-input");
const locationButton = document.getElementById("location-button");
const notification = document.getElementById("notification");
const weatherContainer = document.getElementById("weather-container");
let latestRequest = 0;

async function showWeather(params, requestId) {
    const url = new URL("https://api.openweathermap.org/data/2.5/weather");
    params.set("appid", openWeatherMapAPIKey);
    params.set("units", "metric");
    url.search = params.toString();

    try {
        const response = await fetch(url);
        if (!response.ok) {
            if (response.status === 404) {
                throw new Error("City not found. Please try another city.");
            }
            if (response.status === 401) {
                throw new Error("Weather API key is invalid or not yet active.");
            }
            throw new Error("Unable to load weather. Please try again.");
        }

        const data = await response.json();
        if (requestId !== latestRequest) return;

        document.getElementById("location").textContent =
            [data.name, data.sys.country].filter(Boolean).join(", ");
        document.getElementById("temperature").textContent = Math.round(data.main.temp);
        document.getElementById("description").textContent = data.weather[0].description;
        document.getElementById("humidity").textContent = `${data.main.humidity}%`;
        document.getElementById("wind-speed").textContent = `${data.wind.speed} m/s`;
        weatherContainer.hidden = false;
        notification.textContent = "";
    } catch (error) {
        if (requestId !== latestRequest) return;
        notification.textContent = error instanceof TypeError
            ? "Unable to connect to the weather service. Check your connection."
            : error.message;
    }
}

function startRequest(message) {
    latestRequest += 1;
    weatherContainer.hidden = true;
    notification.textContent = message;
    return latestRequest;
}

searchForm.addEventListener("submit", (event) => {
    event.preventDefault();
    const city = cityInput.value.trim();
    if (!city) {
        startRequest("Please enter a city.");
        cityInput.focus();
        return;
    }
    const requestId = startRequest("Loading weather...");
    showWeather(new URLSearchParams({ q: city }), requestId);
});

locationButton.addEventListener("click", () => {
    const requestId = startRequest("Getting your location...");
    if (!navigator.geolocation) {
        notification.textContent = "Geolocation is not supported by your browser.";
        return;
    }
    navigator.geolocation.getCurrentPosition(
        ({ coords }) => {
            if (requestId !== latestRequest) return;
            notification.textContent = "Loading weather...";
            showWeather(new URLSearchParams({
                lat: coords.latitude,
                lon: coords.longitude
            }), requestId);
        },
        (error) => {
            if (requestId !== latestRequest) return;
            notification.textContent = error.code === 1
                ? "Location access was denied. Allow access or search for a city."
                : "Unable to get your location. Please search for a city.";
        },
        { timeout: 10000 }
    );
});
