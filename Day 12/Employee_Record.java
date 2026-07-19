import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;

    Employee() {
        this.id = 100;
        this.name = "Not Assigned";
        this.salary = 0.0;
    }

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    void displayEmployee() {
        System.out.println("ID: " + id + " | Name: " + name + " | Salary: ₹" + salary);
    }
}

public class Employee_Record {
    public static void main(String[] args) {
        System.out.println("=== EMPLOYEE RECORD SYSTEM ===");
        Scanner sc = new Scanner(System.in);

        Employee emp1 = new Employee();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        Employee emp2 = new Employee(id, name, salary);

        System.out.println("\n--- Employee 1 (Default values) ---");
        emp1.displayEmployee();
        
        System.out.println("\n--- Employee 2 (User Values) ---");
        emp2.displayEmployee();
        
        sc.close();
    }
}
