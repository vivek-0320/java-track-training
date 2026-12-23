import { runMenu } from "./cli/menu";

runMenu().catch((error: unknown) => {
  console.error("Airline system stopped unexpectedly.", error);
  process.exitCode = 1;
});
