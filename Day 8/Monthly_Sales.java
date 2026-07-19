import java.util.Scanner;

public class Monthly_Sales{

    public static void main(String[] args) {
        displayTitle();
        Scanner sc = new Scanner(System.in);
        
        int[] sales = new int[3]; 

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter Sales for Month " + (i + 1) + ": ₹");
            sales[i] = sc.nextInt();
        }
 
        int maxSales = findHighestSales(sales);
        
        System.out.println("\n--- SALES PERFORMANCE ---");
        System.out.println("Highest Monthly Sales: ₹" + maxSales);
        System.out.println("-------------------------");
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== MONTHLY SALES PERFORMANCE ===");
    }

    static int findHighestSales(int[] salesData) {
        int highest = salesData[0]; 
        for (int i = 1; i < salesData.length; i++) {
            if (salesData[i] > highest) {
                highest = salesData[i]; 
            }
        }
        return highest;
    }
}
