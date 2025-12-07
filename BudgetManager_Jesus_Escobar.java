import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

// Transaction Class
class Transaction {
    private String category;
    private double amount;

    public Transaction(String category, double amount) {
        this.category = category;
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "Category: " + category + " | Amount: $" + amount;
    }
}

// BudgetTracker Class
class BudgetTracker {

    private List<Transaction> transactions;
    private final List<String> validCategories;

    public BudgetTracker() {
        this.transactions = new ArrayList<>();
        this.validCategories = List.of("Food", "Bills", "Transport", "Entertainment", "Income", "Other");
    }

    // Add a transaction with validation
    public void addTransaction(String category, double amount) {
        if (!validCategories.contains(category)) {
            System.out.println("Invalid category. Valid categories are: " + validCategories);
            return;
        }
        transactions.add(new Transaction(category, amount));
        System.out.println("Transaction added successfully!");
    }

    // View all transactions
    public void viewTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions recorded yet.");
            return;
        }
        System.out.println("\n--- All Transactions ---");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    // Filter by category
    public void filterByCategory(String category) {
        boolean found = false;
        System.out.println("\n--- Transactions in category: " + category + " ---");
        for (Transaction t : transactions) {
            if (t.getCategory().equalsIgnoreCase(category)) {
                System.out.println(t);
                found = true;
            }
        }
        if (!found) System.out.println("No transactions found in this category.");
    }

    // Calculate totals
    public void calculateTotals() {
        double income = 0, expenses = 0;
        for (Transaction t : transactions) {
            if (t.getAmount() > 0) income += t.getAmount();
            else expenses += t.getAmount();
        }
        System.out.println("\n--- Totals ---");
        System.out.println("Total Income: $" + income);
        System.out.println("Total Expenses: $" + expenses);
        System.out.println("Net Balance: $" + (income + expenses));
    }

    // Display summary by category
    public void displaySummary() {
        HashMap<String, Double> summary = new HashMap<>();
        // Initialize all categories
        for (String cat : validCategories) summary.put(cat, 0.0);

        // Sum amounts per category
        for (Transaction t : transactions) {
            summary.put(t.getCategory(), summary.get(t.getCategory()) + t.getAmount());
        }

        System.out.println("\n--- Category Summary ---");
        for (String cat : validCategories) {
            System.out.println(cat + ": $" + summary.get(cat));
        }
    }

    // Get valid categories for menu display
    public List<String> getValidCategories() {
        return validCategories;
    }
}

// Main Program with Interactive Menu
public class BudgetManager_Jesus_Escobar {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BudgetTracker tracker = new BudgetTracker();
        boolean exit = false;

        System.out.println("===== Welcome to the Budget Manager =====");

        while (!exit) {
            System.out.println("\nPlease choose an option:");
            System.out.println("1. Add Transaction");
            System.out.println("2. View All Transactions");
            System.out.println("3. Filter by Category");
            System.out.println("4. View Totals");
            System.out.println("5. View Category Summary");
            System.out.println("6. Exit");
            System.out.print("Enter choice (1-6): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter category " + tracker.getValidCategories() + ": ");
                    String category = scanner.nextLine();
                    System.out.print("Enter amount (use negative for expenses): ");
                    double amount;
                    try {
                        amount = Double.parseDouble(scanner.nextLine());
                        tracker.addTransaction(category, amount);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount entered.");
                    }
                    break;

                case "2":
                    tracker.viewTransactions();
                    break;

                case "3":
                    System.out.print("Enter category to filter: ");
                    String filterCategory = scanner.nextLine();
                    tracker.filterByCategory(filterCategory);
                    break;

                case "4":
                    tracker.calculateTotals();
                    break;

                case "5":
                    tracker.displaySummary();
                    break;

                case "6":
                    System.out.println("Exiting Budget Manager. Goodbye!");
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
            }
        }

        scanner.close();
    }
}