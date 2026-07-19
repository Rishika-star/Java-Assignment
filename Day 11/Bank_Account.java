import java.util.Scanner;

class BankAccount {
    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Successfully Deposited: ₹" + amount);
    }

    void displaySummary() {
        System.out.println("\n--- ACCOUNT SUMMARY ---");
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Current Balance: ₹" + balance);
        System.out.println("-----------------------");
    }
}

public class Bank_Account{
    public static void main(String[] args) {
        System.out.println("=== BANK OPERATIONS ===");
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount();

        System.out.print("Enter Account Holder Name: ");
        account.accountHolder = sc.nextLine();

        System.out.print("Enter Initial Balance: ₹");
        account.balance = sc.nextDouble();

        System.out.print("Enter Amount to Deposit: ₹");
        double depAmount = sc.nextDouble();

        // Operations run karna
        account.deposit(depAmount);
        account.displaySummary();

        sc.close();
    }
}
