import java.util.Scanner;

class CartItem {
    String itemName;
    int quantity;

    CartItem(String itemName, int quantity) {
        this.itemName = itemName;
        this.quantity = quantity;
    }

    void updateQuantity(int newQuantity) {
        this.quantity = newQuantity; // Modifies the existing state
        System.out.println("Cart Updated successfully!");
    }

    void displayCart() {
        System.out.println("\n--- SHOPPING CART ---");
        System.out.println("Item Name : " + this.itemName);
        System.out.println("Quantity  : " + this.quantity);
        System.out.println("---------------------");
    }
}

public class Shopping_Cart{
    public static void main(String[] args) {
        System.out.println("=== SHOPPING CART INITIALIZATION ===");
        Scanner sc = new Scanner(System.in);

        CartItem item = new CartItem("Wireless Mouse", 1);
        item.displayCart();

        System.out.print("Enter new quantity to update: ");
        int newQty = sc.nextInt();

        item.updateQuantity(newQty);
        item.displayCart();

        sc.close();
    }
}
