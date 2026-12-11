
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        int choice;

        do {
            System.out.println("\n===== SMART EXPENSE ANALYZER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Calculate Total");
            System.out.println("4. Category-wise Report");
            System.out.println("5. Highest Spending Category");
            System.out.println("6. Exit");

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

                    System.out.print("Enter date: ");
                    String date = sc.nextLine();

                    Expense expense = new Expense(
                        name, amount, category, date
                    );

                    manager.addExpense(expense);
                    break;

                case 2:
                    manager.viewExpenses();
                    break;

                case 3:
                    manager.calculateTotal();
                    break;

                case 4:
                    manager.categoryReport();
                    break;

                case 5:
                    manager.highestSpendingCategory();
                    break;

                case 6:
                    System.out.println(
                        "Thank you for using Smart Expense Analyzer!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
