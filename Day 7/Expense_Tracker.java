import java.util.Scanner;

public class Expense_Tracker {

    public static void main(String[] args) {
        displayTitle();
        
        Scanner sc = new Scanner(System.in);
        double[] expenses = new double[7]; 

        for (int i = 0; i < 7; i++) {
            System.out.print("Enter expense for Day " + (i + 1) + " (in ₹): ");
            expenses[i] = sc.nextDouble();
        }

        double totalExpense = calculateTotalExpense(expenses);

        System.out.println("\n--- WEEKLY EXPENSE REPORT ---");
        System.out.printf("Total Money Spent: ₹%.2f\n", totalExpense);
        System.out.println("-----------------------------");
        
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== DAILY EXPENSE TRACKER ===");
    }

    static double calculateTotalExpense(double[] expenses) {
        double total = 0.0;
        for (int i = 0; i < expenses.length; i++) {
            total = total + expenses[i];
        }
        return total;
    }
}
