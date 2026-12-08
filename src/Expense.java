
public class Expense
{

    String name;
    double amount;
    String category;

    public Expense(String name, double amount, String category) {
        this.name = name;
        this.amount = amount;
        this.category = category;
    }

    public void displayExpense() {
        System.out.println("Name: " + name);
        System.out.println("Amount: " + amount);
        System.out.println("Category: " + category);
        System.out.println("----------------------");
    }
}
