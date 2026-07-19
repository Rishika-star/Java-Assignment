import java.util.Scanner;
public class Online_Bill{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Item Name:");
        String name=sc.next();
        System.out.println("Enter Item Price:");
        double price=sc.nextDouble();

        System.out.println("Item Quantity:");
        int quantity=sc.nextInt();


        //Calculations
        double Subtotal=price*quantity;
        double tax=Subtotal*0.05;
        double totalPayable=Subtotal+tax;
        System.out.println("------Online Order Bill-------");
        System.out.println("Item Name:\t"+name);
        System.out.printf("Item Price:\t%.2f\n",price);
        System.out.println("Quantity:\t"+quantity);
        System.out.printf("Subtotal:\t%.2f\n",Subtotal);
        System.out.printf("Tax Applied:\t%.2f\n",tax);
        System.out.printf("Total:\t        %.2f\n",totalPayable);



    }
}