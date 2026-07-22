import java.util.Scanner;

public class Expense_Tracker {
    public static void main(String[] args) {
        System.out.println("=== DAILY EXPENSE TRACKER ===");
        Scanner sc = new Scanner(System.in);

        double[] expenses = new double[7];

        System.out.println("Enter expense figures for all 7 days:");

        for (int i = 0; i < 7; i++) {
            System.out.print("Day " + (i + 1) + " (in ₹): ");
            double dailyInput = sc.nextDouble();

            while (dailyInput < 0) {
                System.out.print("Invalid amount! Expense cannot be negative. Re-enter Day " + (i + 1) + ": ₹");
                dailyInput = sc.nextDouble();
            }
            expenses[i] = dailyInput;
        }

        System.out.print("\nEnter your daily budget limit: ₹");
        double budgetLimit = sc.nextDouble();
        while (budgetLimit < 0) {
            System.out.print("Invalid Limit! Budget limit cannot be negative. Re-enter: ₹");
            budgetLimit = sc.nextDouble();
        }

        double totalSpending = 0;
        int overBudgetDaysCount = 0;

        for (int i = 0; i < 7; i++) {
            totalSpending += expenses[i];

            if (expenses[i] > budgetLimit) {
                overBudgetDaysCount++;
            }
        }

        double averageSpending = totalSpending / 7.0;

        System.out.println("\n--- DAY-WISE LOG SUMMARY ---");
        for (int i = 0; i < 7; i++) {
            System.out.printf("Day %d: Rs. %.2f\n", (i + 1), expenses[i]);
        }

        System.out.println("\nEXPENSE REPORT");
        System.out.printf("Total Spending: Rs. %.2f\n", totalSpending);
        System.out.printf("Average Daily Spending: Rs. %.2f\n", averageSpending);
        System.out.println("Days Above Budget: " + overBudgetDaysCount);
        System.out.println("=====================================");

        sc.close();
    }
}
