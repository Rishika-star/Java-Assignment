import java.util.Scanner;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;   
        this.price = price; 
    }

    double calculateFinalBill() {
        double discount = this.price * 0.05;
        return this.price - discount;
    }
    void displayBill(double finalAmount) {
        System.out.println("\n--- PRODUCT BILL ---");
        System.out.println("Product Name : " + this.name);
        System.out.println("Original Price: ₹" + this.price);
        System.out.println("Final Bill (5% Off): ₹" + finalAmount);
        System.out.println("--------------------");
    }
}

public class Product_Billing {
    public static void main(String[] args) {
        System.out.println("=== PRODUCT BILLING ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Price: ₹");
        double price = sc.nextDouble();

        Product prod = new Product(name, price);
        double finalBill = prod.calculateFinalBill();
        prod.displayBill(finalBill);

        sc.close();
    }
}
