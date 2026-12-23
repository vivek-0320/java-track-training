import { runMenu } from "./menu.js";

async function main() {
  try {
    await runMenu();
  } catch (error) {
    console.error(`\nUnexpected error: ${error.message}`);
  }
}

main();
