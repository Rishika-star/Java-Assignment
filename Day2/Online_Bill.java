import java.util.Scanner;

public class Online_Bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== STATIONERY ONLINE ORDER BILL CALCULATOR ===");

        System.out.print("Enter Item Name: ");
        String itemName = sc.nextLine();

        System.out.print("Item price: ");
        double price = sc.nextDouble();
        while (price <= 0) {
            System.out.print("Invalid price! Item price must be greater than 0: ");
            price = sc.nextDouble();
        }

        System.out.print("Quantity: ");
        int quantity = sc.nextInt();
        while (quantity <= 0) {
            System.out.print("Invalid quantity! Quantity must be 1 or more: ");
            quantity = sc.nextInt();
        }

        System.out.print("Delivery charge: ");
        double deliveryCharge = sc.nextDouble();
        while (deliveryCharge < 0) {
            System.out.print("Invalid charge! Delivery charge cannot be negative: ");
            deliveryCharge = sc.nextDouble();
        }

        System.out.print("Discount percentage (%): ");
        double discountPercentage = sc.nextDouble();
        while (discountPercentage < 0 || discountPercentage > 100) {
            System.out.print("Invalid percentage! Enter a value between 0 and 100: ");
            discountPercentage = sc.nextDouble();
        }

        double subtotal = price * quantity;
        double discountAmount = subtotal * (discountPercentage / 100.0);
        double amountAfterDiscount = subtotal - discountAmount;
        double finalPayableAmount = amountAfterDiscount + deliveryCharge;
        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("ORDER BILL");
        System.out.println("Item Purchased: " + itemName);
        System.out.printf("Subtotal: Rs. %.2f\n", subtotal);
        System.out.printf("Discount: Rs. %.2f\n", discountAmount);
        System.out.printf("Delivery Charge: Rs. %.2f\n", deliveryCharge);
        System.out.printf("Final Payable Amount: Rs. %.2f\n", finalPayableAmount);
        System.out.println("==========================================");

        sc.close();
    }
}
