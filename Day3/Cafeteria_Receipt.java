import java.util.Scanner;
public class Cafeteria_Receipt{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("*******CAFETERIA MENU*******");
        System.out.println("1.Samosa        - ₹20");
        System.out.println("2.Chole Bhature - ₹100");
        System.out.println("3.Masala Chai   - ₹10");
        System.out.println("4.Pastry        - ₹30");
        System.out.println("Choose your item (1,2,3, or 4):");
        int choice=sc.nextInt();
        int qty;
        
        switch(choice){
            case 1:
                System.out.println("Selected:Samosa");
                System.out.println("Enter Quantity:");
                qty = sc.nextInt();
                System.out.println("Total Bill: \u20B9 " + (20 * qty));
                
                break;
            case 2:
                System.out.println("Selected: Chole Bhature"); 
                System.out.println("Enter Quantity:");
                qty = sc.nextInt();
                System.out.println("Total Bill: \u20B9 " + (100 * qty));
                break;
            case 3:
                System.out.println("Selected: Masala Chai"); 
                System.out.println("Enter Quantity:");
                qty = sc.nextInt();
                System.out.println("Total Bill: \u20B9 " + (10 * qty)); // Error alert: typo in previous logic, fixed here
                break; 

            case 4:
                System.out.println("Selected: Pastry"); 
                System.out.println("Enter Quantity:");
                qty = sc.nextInt();
                System.out.println("Total Bill: \u20B9 " + (30 * qty));
                break;
            default:
                System.out.println("Invalid Choice");
                break;
        }


    }
}