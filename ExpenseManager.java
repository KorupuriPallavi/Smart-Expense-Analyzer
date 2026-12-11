
import java.util.ArrayList;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ExpenseManager {

    ArrayList<Expense> expenses = new ArrayList<>();

    // 1. Add Expense - Save to MySQL
    public void addExpense(Expense expense) {

        String sql = "INSERT INTO expenses (title, amount, category, expense_date) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, expense.getName());
                ps.setDouble(2, expense.getAmount());
                ps.setString(3, expense.getCategory());
                ps.setDate(4, java.sql.Date.valueOf(expense.getDate()));

                ps.executeUpdate();

                System.out.println("Expense saved to MySQL successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error saving expense!");
            e.printStackTrace();
        }
    }

    // 2. View All Expenses from MySQL
    public void viewExpenses() {

        String sql = "SELECT * FROM expenses";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 java.sql.ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("----------------");
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("title"));
                    System.out.println("Amount: Rs. " + rs.getDouble("amount"));
                    System.out.println("Category: " + rs.getString("category"));
                    System.out.println("Date: " + rs.getDate("expense_date"));
                }

                if (!found) {
                    System.out.println("No expenses found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving expenses!");
            e.printStackTrace();
        }
    }

    // 3. Calculate Total Expenses
    // 3. Calculate Total Expenses from MySQL
public void calculateTotal() {

    String sql = "SELECT SUM(amount) AS total FROM expenses";

    try (Connection con = DBConnection.getConnection()) {

        if (con == null) {
            return;
        }

        try (PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                double total = rs.getDouble("total");
                System.out.println("Total Expenses: Rs. " + total);
            }
        }

    } catch (SQLException e) {
        System.out.println("Error calculating total!");
        e.printStackTrace();
    }
}
    // 4. Category-wise Report
    // 4. Category-wise Report from MySQL
public void categoryReport() {

    String sql = "SELECT category, SUM(amount) AS total "
               + "FROM expenses GROUP BY category";

    try (Connection con = DBConnection.getConnection()) {

        if (con == null) {
            return;
        }

        try (PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== CATEGORY-WISE REPORT =====");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                    rs.getString("category") +
                    ": Rs. " + rs.getDouble("total")
                );
            }

            if (!found) {
                System.out.println("No expenses found!");
            }
        }

    } catch (SQLException e) {
        System.out.println("Error generating category report!");
        e.printStackTrace();
    }
}

    // 5. Highest Spending Category
    // 5. Highest Spending Category from MySQL
public void highestSpendingCategory() {

    String sql = "SELECT category, SUM(amount) AS total "
               + "FROM expenses "
               + "GROUP BY category "
               + "ORDER BY total DESC "
               + "LIMIT 1";

    try (Connection con = DBConnection.getConnection()) {

        if (con == null) {
            return;
        }

        try (PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("\n===== HIGHEST SPENDING CATEGORY =====");
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Amount: Rs. " + rs.getDouble("total"));
            } else {
                System.out.println("No expenses found!");
            }
        }

    } catch (SQLException e) {
        System.out.println("Error finding highest spending category!");
        e.printStackTrace();
    }
}
}
