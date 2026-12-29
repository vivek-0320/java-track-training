# Skyward flight portal

A simple Angular flight search and booking project demonstrating components, routing, route parameters, query parameters, a shared service, and lazy loading.

## Run the project

```bash
npm install
npm start
```

Open the local URL printed by Angular CLI.

## Routes

- `/home` — welcome page
- `/flights` — search flights by route and passenger count
- `/flights/101?passengers=2` — view flight details
- `/booking/101` — view a confirmed booking (loaded lazily)
- `/bookings` — list your confirmed bookings
- `/about` — about the portal

Flight data and confirmed bookings are managed by `src/app/services/flight.service.ts`. Confirming a booking checks availability, subtracts the passenger count from the remaining seats, and adds the booking to My bookings. The data is kept in memory while the app is running.