import java.util.Scanner;

class BankAccount {
 
    int accountNumber;
    String holderName;
    double balance;

    void initAccount(int accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Transaction Failed: Deposit amount must be positive.");
            return;
        }
        this.balance += amount;
        System.out.println("Successfully Deposited: Rs. " + amount);
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Transaction Failed: Withdrawal amount must be positive.");
            return;
        }
        if (amount > this.balance) {
            System.out.println("❌ Transaction Failed: Insufficient balance to withdraw Rs. " + amount);
            return;
        }
        this.balance -= amount;
        System.out.println("Successfully Withdrawn: Rs. " + amount);
    }

    void displayAccount() {
        System.out.println("\nACCOUNT SUMMARY");
        System.out.println("Account Number: " + this.accountNumber);
        System.out.println("Holder: " + this.holderName);
        System.out.printf("Final Balance: Rs. %.2f\n", this.balance);
    }
}

public class Bank_Account {
    public static void main(String[] args) {
        System.out.println("=== BANK OPERATIONS ===");
        Scanner sc = new Scanner(System.in);

        System.out.println("\n[Enter Details for Account 1]");
        System.out.print("Account number: ");
        int accNum1 = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Holder: ");
        String holder1 = sc.nextLine();

        System.out.print("Opening balance: ");
        double openBalance1 = sc.nextDouble();
        while (openBalance1 < 0) {
            System.out.print("Opening balance cannot be negative! Re-enter: ");
            openBalance1 = sc.nextDouble();
        }

        System.out.print("Deposit: ");
        double depAmt1 = sc.nextDouble();

        System.out.print("Withdrawal: ");
        double withAmt1 = sc.nextDouble();

        BankAccount ac1 = new BankAccount();
        ac1.initAccount(accNum1, holder1, openBalance1);

        System.out.println("\n--- Processing Transactions for Account 1 ---");
        ac1.deposit(depAmt1);
        ac1.withdraw(withAmt1);

        System.out.println("\n[Enter Details for Account 2]");
        System.out.print("Account number: ");
        int accNum2 = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Holder: ");
        String holder2 = sc.nextLine();

        System.out.print("Opening balance: ");
        double openBalance2 = sc.nextDouble();
        while (openBalance2 < 0) {
            System.out.print("Opening balance cannot be negative! Re-enter: ");
            openBalance2 = sc.nextDouble();
        }

        BankAccount ac2 = new BankAccount();
        ac2.initAccount(accNum2, holder2, openBalance2);

        System.out.println("\n--- Processing Transactions for Account 2 ---");
        System.out.print("Enter dynamic amount to withdraw from Account 2: ");
        double withAmt2 = sc.nextDouble();
        ac2.withdraw(withAmt2);

        System.out.println("\n======= FINAL REPORTS =======");
        ac1.displayAccount(); 
        ac2.displayAccount();

        sc.close();
    }
}
