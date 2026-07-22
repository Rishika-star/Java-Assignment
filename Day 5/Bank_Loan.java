import java.util.Scanner;

public class Bank_Loan {
    public static void main(String[] args) {
        System.out.println("=== EMI ESTIMATOR ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Principal amount: ");
        double principal = sc.nextDouble();
        while (principal <= 0) {
            System.out.print("Invalid! Principal amount must be greater than 0: ");
            principal = sc.nextDouble();
        }

        System.out.print("Annual interest rate (%): ");
        double rate = sc.nextDouble();
        while (rate < 0 || rate > 100) {
            System.out.print("Invalid interest rate! Enter between 0 and 100: ");
            rate = sc.nextDouble();
        }

        System.out.print("Loan period in years: ");
        int years = sc.nextInt();
        while (years <= 0) {
            System.out.print("Invalid period! Years must be 1 or more: ");
            years = sc.nextInt();
        }

        System.out.print("Number of months: ");
        int months = sc.nextInt();
        while (months <= 0 || months != (years * 12)) {
            System.out.print("Invalid months matching years! Enter exactly " + (years * 12) + ": ");
            months = sc.nextInt();
        }
        double interest = calculateInterest(principal, rate, years);

        double totalPayable = calculateTotalPayable(principal, interest);

        double monthlyInstallment = calculateMonthlyInstallment(totalPayable, months);

        System.out.println("\nLOAN ESTIMATE");
        System.out.printf("Simple Interest: Rs. %.2f\n", interest);
        System.out.printf("Total Payable: Rs. %.2f\n", totalPayable);
        System.out.printf("Monthly Instalment: Rs. %.2f\n", monthlyInstallment);
        System.out.println("=====================================");

        sc.close();
    }

    public static double calculateInterest(double principal, double rate, int years) {
        return (principal * rate * years) / 100.0;
    }

    public static double calculateTotalPayable(double principal, double interest) {
        return principal + interest;
    }

    public static double calculateMonthlyInstallment(double totalPayable, int months) {
        return totalPayable / months;
    }
}
