# Smart Expense Analyzer

A Java-based expense management application that helps users record, manage, and analyze their daily expenses using JDBC and MySQL.

## About the Project

Smart Expense Analyzer is a console-based Java application developed to make daily expense management easier. Users can add expenses, view their records, calculate total spending, and analyze expenses based on different categories.

The application uses **JDBC (Java Database Connectivity)** to connect Java with a MySQL database. This allows expense records to be stored permanently and retrieved even after the application is closed.

## Features

- Add new expense records.
- View all recorded expenses.
- Store and retrieve expenses using MySQL.
- Organize expenses by category.
- Calculate total expenses.
- Generate category-wise expense reports.
- Identify the highest-spending category.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| MySQL | Database management |
| JDBC | Connecting Java with MySQL |
| VS Code | Development environment |
| MySQL Connector/J | JDBC driver |

## Project Structure

```text
SmartExpenseAnalyzer/
│
├── Main.java
├── Expense.java
├── ExpenseManager.java
├── DBConnection.java
│
├── lib/
│   └── mysql-connector-j-26.10.0.jar
│
├── .gitignore
└── README.md
```

## Database Configuration

1. Install MySQL Server and start the MySQL service.
2. Create a database named `SmartExpenseAnalyzer`.
3. Ensure the required `expenses` table exists with columns matching the Java application.
4. Download MySQL Connector/J and place the JAR file inside the `lib` folder.
5. Set the `DB_PASSWORD` environment variable to your MySQL password.

**Windows PowerShell:**

```powershell
$env:DB_PASSWORD = "YOUR_MYSQL_PASSWORD"
```

Replace the placeholder with your own MySQL password. Do not upload your password to GitHub.

## How to Run the Project

1. Install Java JDK.
2. Install and start MySQL Server.
3. Configure the database and environment variable.
4. Open the project folder in VS Code.
5. Open the VS Code terminal.
6. Compile the Java files:

```powershell
javac -cp ".;lib\mysql-connector-j-26.10.0.jar" *.java
```

7. Run the application:

```powershell
java -cp ".;lib\mysql-connector-j-26.10.0.jar" Main
```

## Learning Outcomes

- Understanding Java programming and OOP concepts.
- Working with ArrayList and HashMap.
- Learning JDBC connectivity.
- Connecting Java applications with MySQL.
- Performing database operations.
- Understanding data storage and retrieval.
- Using Git and GitHub for project management.

## Future Enhancements

- Monthly and yearly expense reports.
- Graphical representation of expenses.
- User login and registration.
- Budget tracking and alerts.
- Improved user interface.

## Author

**Pallavi Korupuri**

B.Tech – Computer Science and Engineering