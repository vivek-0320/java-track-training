# Student Hub

A small Angular learning app with sign-in, student records, and informational pages. Sample student data, registered accounts, and sign-in state live in memory and reset when the page reloads. Authentication is for demonstration only, not production use.

## Run it

From this directory:

```bash
npm install
npm start
```

Open `http://localhost:4200/`. Run `npm run build` for a production build or `npm test` for the unit tests.

## Pages and navigation

- `/` redirects to `/login`; `/register` creates an in-memory account.
- Sign in with username `admin` and password `1234`.
- New accounts can sign in with their registered username and password. Successful sign-in opens the student list; signed-out visitors are redirected to login when opening protected pages.
- `routerLink` changes pages without a full browser reload, and `routerLinkActive` marks the current navigation link.
- `/student/:id` reads a student ID from the URL. Unknown URLs show the not-found page.
- The navigation includes home, students, about, and contact pages, with sign-out available while logged in.
