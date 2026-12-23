import { createInterface } from "node:readline";
import { stdin, stdout } from "node:process";

export const readline = createInterface({
  input: stdin,
  crlfDelay: Infinity,
});

const answers: string[] = [];
let inputClosed = false;
let waiting:
  | {
      resolve: (answer: string) => void;
      reject: (error: Error) => void;
    }
  | undefined;

readline.on("line", (answer) => {
  if (waiting) {
    const current = waiting;
    waiting = undefined;
    current.resolve(answer);
  } else {
    answers.push(answer);
  }
});

readline.on("close", () => {
  inputClosed = true;
  if (waiting) {
    const current = waiting;
    waiting = undefined;
    current.reject(new Error("Input stream closed."));
  }
});

export async function ask(question: string): Promise<string> {
  stdout.write(question);

  const answer = answers.shift();
  if (answer !== undefined) {
    return answer;
  }

  if (inputClosed) {
    throw new Error("Input stream closed.");
  }

  return new Promise((resolve, reject) => {
    waiting = { resolve, reject };
  });
}
