import java.util.Scanner;

public class Bank_Loan {

    // Main Method: Owner Work
    public static void main(String[] args) {
        
        displayTitle(); 
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Total Loan Amount: ");
        double loanAmount = sc.nextDouble();
        
        System.out.print("Enter Loan Tenure (in years): ");
        int years = sc.nextInt();

        int totalMonths = calculateMonths(years);
        double emi = calculateEMI(loanAmount, totalMonths);

        displayEMI(emi);
        
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== EMI ESTIMATOR ===");
    }

    static int calculateMonths(int years) {
        return years * 12;
    }

    static double calculateEMI(double loanAmount, int totalMonths) {
        return loanAmount / totalMonths;
    }

    static void displayEMI(double emi) {
        System.out.println("\n--- RESULT ---");
        System.out.printf("Your Monthly EMI is: %.2f\n", emi);
        System.out.println("--------------");
    }
}
