import java.util.Scanner;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee() {
        this.id = 0;
        this.name = "N/A";
        this.department = "Bench";
        this.salary = 0.0;
    }
    Employee(String name, double salary) {
        this.id = -1; 
        this.name = name;
        this.department = "General";
        this.salary = salary;
    }

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
    
    void displayEmployee(String constructorLabel) {
        System.out.println("\n--- EMPLOYEE RECORD (" + constructorLabel + ") ---");
        System.out.println("Employee ID: " + (this.id == -1 ? "Not Generated" : this.id));
        System.out.println("Name       : " + this.name);
        System.out.println("Department : " + this.department);
        System.out.println("Salary     : ₹" + this.salary);
        System.out.println("----------------------------------------------");
    }
}

public class Employee_Record {
    public static void main(String[] args) {
        System.out.println("=== EMPLOYEE RECORD SYSTEM ===");
        Scanner sc = new Scanner(System.in);

        Employee emp1 = new Employee();

        System.out.println("\n[Enter details for Employee 2]");
        System.out.print("Name: ");
        String name2 = sc.nextLine();
        
        System.out.print("Salary: ₹");
        double salary2 = sc.nextDouble();

        while (salary2 < 0) {
            System.out.print("Invalid! Salary cannot be negative. Re-enter: ₹");
            salary2 = sc.nextDouble();
        }
        sc.nextLine(); 
        Employee emp2 = new Employee(name2, salary2);

        System.out.println("\n[Enter details for Employee 3]");
        System.out.print("ID: ");
        int id3 = sc.nextInt();
        while (id3 <= 0) {
            System.out.print("Invalid! ID must be a positive integer. Re-enter: ");
            id3 = sc.nextInt();
        }
        sc.nextLine(); 

        System.out.print("Name: ");
        String name3 = sc.nextLine();

        System.out.print("Department: ");
        String dept3 = sc.nextLine();

        System.out.print("Salary: ₹");
        double salary3 = sc.nextDouble();
        while (salary3 < 0) {
            System.out.print("Invalid! Salary cannot be negative. Re-enter: ₹");
            salary3 = sc.nextDouble();
        }

        Employee emp3 = new Employee(id3, name3, dept3, salary3);

        System.out.println("\n======= GENERATING COMPARISON REPORT =======");
        emp1.displayEmployee("1. Default Constructor");
        emp2.displayEmployee("2. Two-Parameter Constructor");
        emp3.displayEmployee("3. Complete Details Constructor");

        sc.close();
    }
}
