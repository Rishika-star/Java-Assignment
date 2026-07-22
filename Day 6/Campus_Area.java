import java.util.Scanner;

public class Campus_Area {
    public static void main(String[] args) {
        System.out.println("=== CAMPUS AREA CALCULATOR ===");
        Scanner sc = new Scanner(System.in);
        System.out.println("\nSelect Shape Tier:");
        System.out.println("1. Square Space");
        System.out.println("2. Rectangle Room");
        System.out.println("3. Circular Garden");
        System.out.print("Enter choice (1-3): ");
        int choice = sc.nextInt();

        while (choice < 1 || choice > 3) {
            System.out.print("Invalid Choice! Please enter a value between 1 and 3: ");
            choice = sc.nextInt();
        }
        double computedArea = 0;
        String shapeLabel = "";
        switch (choice) {
            case 1:
                shapeLabel = "Square";
                System.out.print("Enter Side length: ");
                double side = sc.nextDouble();

                while (side <= 0) {
                    System.out.print("Side must be greater than 0. Re-enter: ");
                    side = sc.nextDouble();
                }
                computedArea = area(side);
                break;

            case 2:
                shapeLabel = "Rectangle";
                System.out.print("Enter Length: ");
                double length = sc.nextDouble();
                while (length <= 0) {
                    System.out.print("Length must be greater than 0. Re-enter: ");
                    length = sc.nextDouble();
                }

                System.out.print("Enter Width: ");
                double width = sc.nextDouble();
                while (width <= 0) {
                    System.out.print("Width must be greater than 0. Re-enter: ");
                    width = sc.nextDouble();
                }
                computedArea = area(length, width);
                break;

            case 3:
                shapeLabel = "Circular Garden";
                System.out.print("Enter Radius: ");
                int radius = sc.nextInt();
                while (radius <= 0) {
                    System.out.print("Radius must be greater than 0. Re-enter: ");
                    radius = sc.nextInt();
                }
                computedArea = area(radius);
                break;
        }

        System.out.println("\nAREA RESULT");
        System.out.println("Shape: " + shapeLabel);
        System.out.printf("Area: %.2f square units\n", computedArea);
        System.out.println("=====================================");

        sc.close();
    }

    public static double area(double side) {
        return side * side;
    }

    public static double area(double length, double width) {
        return length * width;
    }

    public static double area(int radius) {
        return Math.PI * radius * radius;
    }
}
