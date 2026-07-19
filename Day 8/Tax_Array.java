import java.util.Scanner;

public class Tax_Array {

    public static void main(String[] args) {
        displayTitle();
        Scanner sc = new Scanner(System.in);
        
        double[] originalPrices = new double[3]; 

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter price for Item " + (i + 1) + ": ₹");
            originalPrices[i] = sc.nextDouble();
        }

        double[] finalPrices = applyTax(originalPrices);
        
        System.out.println("\n--- TAX ADJUSTED PRICES (10% GST Added) ---");
        for (int i = 0; i < finalPrices.length; i++) {
            System.out.printf("Item %d Final Price: ₹%.2f\n", (i + 1), finalPrices[i]);
        }
        System.out.println("-------------------------------------------");
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== TAX ADJUSTED ARRAY UTILITY ===");
    }

    static double[] applyTax(double[] prices) {
        double[] updatedPrices = new double[prices.length]; 
        
        for (int i = 0; i < prices.length; i++) {
            updatedPrices[i] = prices[i] + (prices[i] * 0.10); 
        }
        
        return updatedPrices; 
    }
}
