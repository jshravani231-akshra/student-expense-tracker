
import java.util.Scanner;

public class Main {

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    ExpenseManager manager = new ExpenseManager();

    int choice;

    do {
      System.out.println("\n===== STUDENT EXPENSE TRACKER =====");
      System.out.println("1. Add Expense");
      System.out.println("2. View Expenses");
      System.out.println("3. Calculate Total");
      System.out.println("4. Exit");

      System.out.print("Enter your choice: ");
      choice = sc.nextInt();
      sc.nextLine();

      switch (choice) {

        case 1:
          System.out.print("Enter expense name: ");
          String name = sc.nextLine();

          System.out.print("Enter amount: ");
          double amount = sc.nextDouble();
          sc.nextLine();

          System.out.print("Enter category: ");
          String category = sc.nextLine();

          manager.addExpense(name, amount, category);
          break;

        case 2:
          manager.viewExpenses();
          break;

        case 3:
          manager.calculateTotal();
          break;

        case 4:
          System.out.println("Thank you!");
          break;

        default:
          System.out.println("Invalid choice!");
      }

    } while (choice != 4);

    sc.close();
  }
}

