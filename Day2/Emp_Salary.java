import java.util.Scanner;

public class Emp_Salary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== EMPLOYEE SALARY SLIP GENERATOR ===");

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Basic salary: ");
        double basicSalary = sc.nextDouble();

        while (basicSalary <= 0) {
            System.out.print("Invalid salary amount! Please enter a positive basic salary: ");
            basicSalary = sc.nextDouble();
        }

        double hra = (basicSalary * 20.0) / 100.0;
        double da = (basicSalary * 10.0) / 100.0;
        double pf = (basicSalary * 12.0) / 100.0;
        double grossSalary = basicSalary + hra + da;
        double netSalary = grossSalary - pf;
        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("SALARY SLIP");
        System.out.println("Employee Name: " + name);
        System.out.printf("Basic Salary: Rs. %.2f\n", basicSalary);
        System.out.printf("HRA (20%%): Rs. %.2f\n", hra);
        System.out.printf("DA (10%%): Rs. %.2f\n", da);
        System.out.printf("PF (12%%): Rs. %.2f\n", pf);
        System.out.printf("Gross Salary: Rs. %.2f\n", grossSalary);
        System.out.printf("Net Salary: Rs. %.2f\n", netSalary);
        System.out.println("=================================");

        sc.close();
    }
}
