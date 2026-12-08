
import java.util.ArrayList;

public class ExpenseManager {

    ArrayList<Expense> expenses = new ArrayList<>();

    public void addExpense(String name, double amount, String category) {
        Expense e = new Expense(name, amount, category);
        expenses.add(e);

        System.out.println("Expense added successfully!");
    }

    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        for (Expense e : expenses) {
            e.displayExpense();
        }
    }

    public void calculateTotal() {
        double total = 0;

        for (Expense e : expenses) {
            total += e.amount;
        }

        System.out.println("Total Expenses: ₹" + total);
    }
}
