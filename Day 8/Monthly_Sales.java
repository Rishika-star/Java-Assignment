import java.util.Scanner;

public class Monthly_Sales {
    public static void main(String[] args) {
        System.out.println("=== MONTHLY SALES PERFORMANCE ===");
        Scanner sc = new Scanner(System.in);

        double[] yearlySales = new double[12];

        readMonthlySales(yearlySales, sc);

        System.out.print("\nEnter sales target to check: ");
        double salesTarget = sc.nextDouble();
        while (salesTarget < 0) {
            System.out.print("Invalid Target! Target cannot be negative. Re-enter: ");
            salesTarget = sc.nextDouble();
        }

        double totalAnnualSales = calculateTotal(yearlySales);

        double averageMonthlySales = calculateAverage(yearlySales);

        int targetAchievedMonths = countTargetMonths(yearlySales, salesTarget);

        System.out.println("\nANNUAL SALES PERFORMANCE REPORT");
        System.out.println("=============================================");
        System.out.printf("Annual Sales Total    : ₹%.2f\n", totalAnnualSales);
        System.out.printf("Average Monthly Sales : ₹%.2f\n", averageMonthlySales);
        System.out.println("Months Target Met     : " + targetAchievedMonths + " month(s)");
        System.out.println("=============================================");

        sc.close();
    }

    public static void readMonthlySales(double[] sales, Scanner sc) {
        System.out.println("\nEnter sales figures for all 12 months:");
        for (int i = 0; i < sales.length; i++) {
            System.out.print("Month " + (i + 1) + ": ₹");
            double monthlyInput = sc.nextDouble();
            while (monthlyInput < 0) {
                System.out.print("Invalid amount! Sales cannot be negative. Re-enter Month " + (i + 1) + ": ₹");
                monthlyInput = sc.nextDouble();
            }
            sales[i] = monthlyInput;
        }
    }

    public static double calculateTotal(double[] sales) {
        double grandTotal = 0;
        for (int i = 0; i < sales.length; i++) {
            grandTotal += sales[i];
        }
        return grandTotal;
    }

    public static double calculateAverage(double[] sales) {
        
        double total = calculateTotal(sales);
        return total / sales.length;
    }

    public static int countTargetMonths(double[] sales, double target) {
        int continuousMonthCount = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= target) {
                continuousMonthCount++;
            }
        }
        return continuousMonthCount;
    }
}
