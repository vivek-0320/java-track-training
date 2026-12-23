import { runMenu } from "./menu.js";

try {
  await runMenu();
} catch (error) {
  console.error(`\nApplication error: ${error.message}`);
  process.exitCode = 1;
}
