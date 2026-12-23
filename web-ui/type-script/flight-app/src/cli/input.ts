import * as readline from "node:readline/promises"

export const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
})

export async function ask(question: string): Promise<string | null> {
    try {
        return await rl.question(question)
    } catch (error: unknown) {
        if (
            typeof error === "object"
            && error !== null
            && "code" in error
            && error.code === "ERR_USE_AFTER_CLOSE"
        ) {
            return null
        }

        throw error
    }
}
