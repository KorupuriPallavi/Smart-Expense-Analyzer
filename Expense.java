
public class Expense {

    private String name;
    private double amount;
    private String category;
    private String date;

    // Constructor
    public Expense(String name, double amount, String category, String date) {
        this.name = name;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // Display expense details
    public void displayExpense() {
        System.out.println("Name: " + name);
        System.out.println("Amount: " + amount);
        System.out.println("Category: " + category);
        System.out.println("Date: " + date);
    }

    // Getter for amount
    public double getAmount() {
        return amount;
    }
    public String getCategory() {
    return category;
    }
    public String getName() {
    return name;
}

public String getDate() {
    return date;
}
}
