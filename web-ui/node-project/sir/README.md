# Smart Location Finder

A Node.js command-line application for detecting the location associated with the current IP address, searching for cities, and keeping a local search history and favourites list.

## Requirements

- Node.js 18 or newer
- npm
- An optional IPinfo token for authenticated IP-based location detection

## Setup

From this directory, install dependencies:

```powershell
npm install
```

Create or update `.env`:

```env
IPINFO_TOKEN=your_ipinfo_token
```

The token is optional; the application requests the public IPinfo endpoint when it is not configured. Keep `.env` private and do not commit it.

## Run

```powershell
npm start
```

## Main menu

1. Detect the current location with IPinfo.
2. Search a city using the Open-Meteo geocoding API.
3. View persistent search history.
4. View, add, or remove favourite cities.
5. Exit.

Search history and favourites are stored in `history.json` in this project directory. Repeated searches are retained in history; favourite names are unique, ignoring letter case.

## Project files

- `app.js` starts the application.
- `menu.js` implements terminal input and menu flow.
- `cityInfo.js` calls the location APIs and formats location results.
- `history.js` reads and writes search history and favourites.
- `.env` contains the optional IPinfo token.
- `history.json` contains local search and favourite data.
