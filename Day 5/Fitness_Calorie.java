import java.util.Scanner;

public class Fitness_Calorie {
    public static void main(String[] args) {
        System.out.println("=== FITNESS MONITOR SYSTEM ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Weight in kg: ");
        double weight = sc.nextDouble();
        while (weight <= 0 || weight > 500) {
            System.out.print("Invalid weight! Enter a realistic value in kg: ");
            weight = sc.nextDouble();
        }

        System.out.print("Height in metres: ");
        double height = sc.nextDouble();
        while (height <= 0 || height > 3.0) {
            System.out.print("Invalid height! Enter a realistic value in metres: ");
            height = sc.nextDouble();
        }
        double bmi = calculateBMI(weight, height);

        String category = getBMICategory(bmi);

        String recommendation = "";
        if (category.equals("Underweight")) {
            recommendation = "Focus on a nutrient-dense diet and progressive strength training.";
        } else if (category.equals("Normal")) {
            recommendation = "Maintain regular exercise and balanced diet.";
        } else {
            recommendation = "Incorporate low-impact cardio activities and monitor dynamic calorie deficits.";
        }

        System.out.println("\nFITNESS REPORT");
        System.out.printf("BMI: %.2f\n", bmi);
        System.out.println("Category: " + category);
        System.out.println("Recommendation: " + recommendation);
        System.out.println("=====================================");

        sc.close();
    }

    public static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }

    public static String getBMICategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi >= 18.5 && bmi < 25.0) {
            return "Normal";
        } else if (bmi >= 25.0 && bmi < 30.0) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
}
