import java.util.Scanner;

public class Tax_Array {
    public static void main(String[] args) {
        System.out.println("=== GST BILLING ADJUSTMENT UTILITY ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of items: ");
        int numItems = sc.nextInt();

        while (numItems <= 0) {
            System.out.print("Invalid item count! Enter at least 1 item: ");
            numItems = sc.nextInt();
        }

        double[] originalPrices = new double[numItems];
        System.out.println("Enter prices for " + numItems + " items:");
        for (int i = 0; i < numItems; i++) {
            System.out.print("Item " + (i + 1) + " Price: ₹");
            double inputPrice = sc.nextDouble();

            while (inputPrice < 0) {
                System.out.print("Price cannot be negative! Re-enter Item " + (i + 1) + " Price: ₹");
                inputPrice = sc.nextDouble();
            }
            originalPrices[i] = inputPrice;
        }

        System.out.print("\nEnter GST percentage: ");
        double gstPercentage = sc.nextDouble();
        while (gstPercentage < 0 || gstPercentage > 100) {
            System.out.print("Invalid GST percentage! Enter a value between 0 and 100: ");
            gstPercentage = sc.nextDouble();
        }

        double[] taxAdjustedPrices = addTax(originalPrices, gstPercentage);

        System.out.println("\n==========================================");
        System.out.println("          FINAL GST BILLING REPORT        ");
        System.out.println("==========================================");
        System.out.printf("%-10s %-16s %-16s\n", "Item No.", "Base Price (₹)", "With GST (₹)");
        System.out.println("------------------------------------------");
        
        for (int i = 0; i < numItems; i++) {
            System.out.printf("Item %-6d %-16.2f %-16.2f\n", 
                (i + 1), originalPrices[i], taxAdjustedPrices[i]);
        }
        System.out.println("==========================================");

        sc.close();
    }

    public static double[] addTax(double[] prices, double taxRate) {
        double[] adjustedPrices = new double[prices.length];

        for (int i = 0; i < prices.length; i++) {
            adjustedPrices[i] = prices[i] + (prices[i] * (taxRate / 100.0));
        }

        return adjustedPrices;
    }
}
