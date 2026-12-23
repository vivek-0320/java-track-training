// 1. Union type: restricts categories to exact allowed values
type Category = "food" | "travel" | "bills" | "other";

// 2. Interface: defines the exact shape of an Expense object
interface Expense {
  id: number;
  title: string;
  amount: number;
  category: Category;
  paidViaUPI?: boolean; // Optional property (?)
}

class ExpenseTracker {
  private expenses: Expense[] = [];

  add(expense: Expense): void {
    this.expenses.push(expense);
  }

  getTotal(category?: Category): number {
    const list = category
      ? this.expenses.filter((e) => e.category === category)
      : this.expenses;

    return list.reduce((sum, e) => sum + e.amount, 0);
  }

  printSummary(): void {
    console.log("--- Expense Summary ---");
    for (const e of this.expenses) {
      const mode = e.paidViaUPI ? "UPI" : "Cash/Card";
      console.log(`#${e.id} | ${e.title} (${e.category}) — ₹${e.amount} [${mode}]`);
    }
    console.log(`Total Spent: ₹${this.getTotal()}`);
  }
}

// --- Run the demo ---
const tracker = new ExpenseTracker();

tracker.add({ id: 1, title: "Filter Coffee", amount: 60, category: "food", paidViaUPI: true });
tracker.add({ id: 2, title: "Auto to Office", amount: 120, category: "travel", paidViaUPI: true });
tracker.add({ id: 3, title: "Broadband Bill", amount: 999, category: "bills" });

tracker.printSummary();
console.log(`Food Total: ₹${tracker.getTotal("food")}`);