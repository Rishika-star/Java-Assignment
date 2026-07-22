import java.util.Scanner;

public class Cafeteria_Receipt {
    public static void main(String[] args) {
        System.out.println("=== CAFETERIA RECEIPT UTILITY ===");
        Scanner sc = new Scanner(Scanner.class.cast(new Scanner(System.in)));
        System.out.print("Item name: ");
        String itemName = sc.nextLine();

        System.out.print("Unit price: ");
        double unitPrice = sc.nextDouble();
        while (unitPrice <= 0) {
            System.out.print("Invalid price! Unit price must be greater than 0: ");
            unitPrice = sc.nextDouble();
        }

        System.out.print("Quantity: ");
        int quantity = sc.nextInt();
        while (quantity <= 0) {
            System.out.print("Invalid quantity! Quantity must be 1 or more: ");
            quantity = sc.nextInt();
        }

        System.out.print("GST rate (%): ");
        double gstRate = sc.nextDouble();
        while (gstRate < 0 || gstRate > 100) {
            System.out.print("Invalid GST rate! Enter a valid percentage (0-100): ");
            gstRate = sc.nextDouble();
        }
        double subtotal = unitPrice * quantity;
        double gstAmount = subtotal * (gstRate / 100.0);
        double grandTotal = subtotal + gstAmount;
        System.out.println("\nCAFETERIA RECEIPT");
        System.out.println("Item: " + itemName);
        System.out.printf("Subtotal: Rs. %.2f\n", subtotal);
        System.out.printf("GST: Rs. %.2f\n", gstAmount);
        System.out.printf("Grand Total: Rs. %.2f\n", grandTotal);
        System.out.println("=================================");

        sc.close();
    }
}
