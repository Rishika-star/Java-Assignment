import java.util.Scanner;

public class Wallet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== DIGITAL WALLET SIMULATION ===");
        double balance = 1000.00; 
        int systemPin = 1234;     
        int choice;

        do {
            System.out.println("\n--- WALLET MENU ---");
            System.out.println("1. Add Money");
            System.out.println("2. Make a Payment");
            System.out.println("3. View Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to add: Rs. ");
                    double addAmount = sc.nextDouble();

                    while (addAmount <= 0) {
                        System.out.print("Invalid amount! Amount to add must be positive. Re-enter: Rs. ");
                        addAmount = sc.nextDouble();
                    }
                    
                    balance += addAmount;
                    System.out.println("Money added successfully.");
       
                    System.out.printf("Current Balance: Rs. %.2f\n", balance);
                    break;

                case 2:
                    System.out.print("Enter amount to pay: Rs. ");
                    double payAmount = sc.nextDouble();

         
                    if (payAmount <= 0) {
                        System.out.println(" Transaction Failed: Payment amount must be positive.");
                    } else if (payAmount > balance) {
                        System.out.println("Transaction Failed: Insufficient Balance.");
                    } else {
 
                        System.out.print("Enter 4-digit PIN: ");
                        int enteredPin = sc.nextInt();
                        
                        if (enteredPin == systemPin) {
                            balance -= payAmount;
                            System.out.println("Payment completed.");
                            // 73. Display the updated balance after successful transaction
                            System.out.printf("Current Balance: Rs. %.2f\n", balance);
                        } else {
                            System.out.println("Transaction Failed: Incorrect security PIN entered.");
                        }
                    }
                    break;

                case 3:
                    System.out.println("\nDIGITAL WALLET");
                    System.out.printf("Current Balance: Rs. %.2f\n", balance);
                    break;

                case 4:
                    System.out.println("Thank you.");
                    break;

                default:
                    System.out.println("Invalid Choice! Please enter a value between 1 and 4.");
                    break;
            }

        } while (choice != 4); 

        sc.close();
    }
}
