# Skyward Flight Portal

An Angular airline portal demonstrating routing, route parameters, query parameters, and flight search.

## Run locally

```bash
npm install
npm start
```

Open `http://localhost:4200/`. To create a production build, run `npm run build`.

## Routes

- `/home` — home page
- `/flights` — search the available flights by source and destination
- `/flights/101` — view flight details by ID
- `/flights/101?class=Business` — view flight details with a travel class
- `/bookings` — bookings page
- `/about` — about the portal

Invalid URLs display the Not Found page.
