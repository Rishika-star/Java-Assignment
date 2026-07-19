import java.util.Scanner;
public class Parking_Fee{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Vehicle Type:");
        System.out.println("1. Bike");
        System.out.println("1. Car");
        System.out.print("Enter choice (1 or 2): "); 
        int choice=sc.nextInt();
        
        System.out.println("Parking Hours:");
        int hours=sc.nextInt();

        int rate=0;
        switch(choice){
            case 1:
                rate=50;
                break;
            case 2:
                rate=100;
                break;    
            default:
                System.out.println("Invalid Choice!");
                break;
        }
        int totalFee = rate * hours;
        System.out.println("\n******* PARKING RECEIPT *******");
        System.out.println("Hours Parked: " + hours);
        System.out.println("Total Fee: ₹" + totalFee);
        System.out.println("*********************************");
    } 
}