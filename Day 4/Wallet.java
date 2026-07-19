import java.util.Scanner;
public class Wallet{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Balance:");
        int balance=sc.nextInt();
        System.out.println("Enter User Name:");
        String name=sc.next();
        System.out.println("Enter Receipent Mobile no.:");
        int mobile=sc.nextInt();
        System.out.println("Enter Amount to send:");
        int sendAmount=sc.nextInt();
        System.out.println("Enter PIN:");
        int pin=sc.nextInt();
       if(sendAmount <= balance){
        balance = balance - sendAmount; 
         System.out.println("\n******* TRANSACTION RECEIPT *******");
         System.out.println("Sender Name: "     +name);
        System.out.println("Amount Attempted: ₹" + sendAmount);
        System.out.println("Status: TRANSACTION SUCCESSFUL");
        System.out.println("Current Balance: ₹" +balance);
        System.out.println("*********************************");

       }
       else {
            
            System.out.println("\n******* TRANSACTION RECEIPT *******");
            System.out.println("Sender Name: " +name);
            System.out.println("Amount Attempted: ₹" + sendAmount);
            System.out.println("Status: FAILED (Insufficient Balance)");
            System.out.println("***********************************");

    }

}
}