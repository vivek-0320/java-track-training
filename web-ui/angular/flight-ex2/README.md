# Flight Portal

An Angular airline reservation demo with nested dashboard routes, lazy-loaded pages, authentication, and booking/check-in flows.

## Demo access

- Username: `admin`
- Password: `1234`

Sign in at `/login`. The protected dashboard is at `/dashboard`, with nested routes for flights, my bookings, check-in, and reports. Flight details use `/flights/:id` and accept `class` and `passengers` query parameters. A sample reservation (`TAP-DEMO201`) is included for the bookings and check-in pages. Reservations and authentication are kept for the current browser tab session.

## Run locally

```bash
npm install
npm start
```

Open `http://localhost:4200/`.

## Build and test

```bash
npm run build
npm test
```
