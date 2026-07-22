import java.util.Scanner;

class CartItem {
    String itemName;
    double unitPrice;
    int quantity;

    CartItem(String itemName, double unitPrice, int quantity) {
        this.itemName = itemName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public CartItem updateQuantity(int quantity) {
        
        this.quantity = quantity;
        
        System.out.println("[Log]: Quantity updated to " + this.quantity);

        return this;
    }

    public CartItem applyBulkDiscount() {
        if (this.quantity >= 5) {
            this.unitPrice = this.unitPrice * 0.9; // 10% discount for bulk
            System.out.println("[Log]: 10% Bulk discount applied to unit price!");
        }
        return this;
    }
    public double calculateAmount() {
        return this.unitPrice * this.quantity;
    }

    void displayItemDetails() {
        System.out.println("\n--- CART ITEM DETAILS ---");
        System.out.println("Item Name   : " + this.itemName);
        System.out.println("Unit Price  : ₹" + this.unitPrice);
        System.out.println("Quantity    : " + this.quantity);
        System.out.println("Total Amount: ₹" + this.calculateAmount());
        System.out.println("-------------------------");
    }
}

public class ShoppingCartSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== SHOPPING CART MANAGER ===");

        System.out.print("Item: ");
        String name = sc.nextLine();

        System.out.print("Unit price: ");
        double price = sc.nextDouble();
        while (price <= 0) {
            System.out.print("Invalid price! Price must be greater than 0: ");
            price = sc.nextDouble();
        }

        System.out.print("Initial quantity: ");
        int initialQty = sc.nextInt();
        while (initialQty < 0) {
            System.out.print("Invalid quantity! Cannot be negative: ");
            initialQty = sc.nextInt();
        }

        System.out.print("Updated quantity: ");
        int updatedQty = sc.nextInt();
        while (updatedQty < 0) {
            System.out.print("Invalid quantity! Cannot be negative: ");
            updatedQty = sc.nextInt();
        }

        CartItem item = new CartItem(name, price, initialQty);
        System.out.println("\nInitial State:");
        item.displayItemDetails();

        System.out.println("\nExecuting Chained Operation...");

        double finalAmount = item.updateQuantity(updatedQty)
                                 .applyBulkDiscount()
                                 .calculateAmount();

        System.out.println("\n======= FINAL BILL SUMMARY =======");
        item.displayItemDetails();
        System.out.println("Returned value from chain execution: ₹" + finalAmount);
        System.out.println("==================================");

        sc.close();
    }
}
