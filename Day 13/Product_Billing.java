import java.util.Scanner;

class Product {
    String productId;
    String name;
    double price;
    int quantity;

    Product(String productId, String name, double price, int quantity) {

        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double calculateTotalValue() {
        return this.price * this.quantity;
    }
    void displayProduct() {
        System.out.println("\n--- PRODUCT DETAILS ---");
        System.out.println("Product ID  : " + this.productId);
        System.out.println("Product Name: " + this.name);
        System.out.println("Unit Price  : ₹" + this.price);
        System.out.println("Quantity    : " + this.quantity);
        System.out.println("Total Value : ₹" + this.calculateTotalValue());
        System.out.println("------------------------");
    }
}

public class Product_Billing {
    public static void main(String[] args) {
        System.out.println("=== INVENTORY MANAGEMENT SYSTEM ===");
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Number of unique products to add: ");
        int totalProducts = sc.nextInt();

        while (totalProducts <= 0) {
            System.out.print("Invalid! Enter at least 1 product: ");
            totalProducts = sc.nextInt();
        }

        Product[] inventory = new Product[totalProducts];
        
        for (int i = 0; i < totalProducts; i++) {
            System.out.println("\nEnter Details for Product " + (i + 1) + ":");
            sc.nextLine(); 
            
            System.out.print("Product ID: ");
            String productId = sc.nextLine();
            
            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Price: ₹");
            double price = sc.nextDouble();
            while (price < 0) {
                System.out.print("Price cannot be negative! Enter again: ₹");
                price = sc.nextDouble();
            }
 
            System.out.print("Quantity: ");
            int quantity = sc.nextInt();
            while (quantity < 0) {
                System.out.print("Quantity cannot be negative! Enter again: ");
                quantity = sc.nextInt();
            }

            inventory[i] = new Product(productId, name, price, quantity);
        }
 
        System.out.println("\n======= INVENTORY STOCK REPORT =======");
        double totalInventoryValue = 0;
        
        for (int i = 0; i < totalProducts; i++) {
            inventory[i].displayProduct();
            totalInventoryValue += inventory[i].calculateTotalValue();
        }
        
        System.out.println("\n======================================");
        System.out.println("Cumulative Inventory Value: ₹" + totalInventoryValue);
        System.out.println("======================================");
        
        sc.close();
    }
}
