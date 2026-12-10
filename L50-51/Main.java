
import java.util.*;
import java.util.function.*;

class Employee {

    private int id;
    private String name;
    private double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + salary;
    }
}

public class Main {

    public static void main(String[] args) {

        // 1. Create Employee List
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Aman", 45000));
        employees.add(new Employee(102, "Priya", 65000));
        employees.add(new Employee(103, "Rahul", 35000));
        employees.add(new Employee(104, "Neha", 75000));
        employees.add(new Employee(105, "Karan", 55000));

        System.out.println("Original Employee List:");

        employees.forEach(System.out::println);

        // 2. Anonymous Comparator
        Collections.sort(employees, new Comparator<Employee>() {

            @Override
            public int compare(Employee e1, Employee e2) {
                return Double.compare(
                    e1.getSalary(),
                    e2.getSalary()
                );
            }
        });

        System.out.println("\nSorted using Anonymous Comparator:");

        employees.forEach(System.out::println);

        // 3. Lambda Comparator
        employees.sort(
            (e1, e2) ->
                Double.compare(e2.getSalary(), e1.getSalary())
        );

        System.out.println("\nSorted using Lambda (Highest Salary First):");

        employees.forEach(System.out::println);

        // 4. Predicate - Filter employees
        Predicate<Employee> highSalary =
            e -> e.getSalary() > 50000;

        System.out.println("\nEmployees with Salary > 50000:");

        employees.stream()
                 .filter(highSalary)
                 .forEach(System.out::println);

        // 5. Function - Transform employee name
        Function<Employee, String> getUppercaseName =
            e -> e.getName().toUpperCase();

        System.out.println("\nEmployee Names in Uppercase:");

        employees.stream()
                 .map(getUppercaseName)
                 .forEach(System.out::println);

        // 6. Consumer - Display employee
        Consumer<Employee> displayEmployee =
            e -> System.out.println(e);

        System.out.println("\nUsing Consumer:");

        employees.forEach(displayEmployee);

        // 7. Supplier - Generate Employee
        Supplier<Employee> newEmployee =
            () -> new Employee(106, "Simran", 60000);

        Employee generated = newEmployee.get();

        System.out.println("\nEmployee Generated using Supplier:");

        System.out.println(generated);

        // 8. Method Reference
        System.out.println("\nUsing Method Reference:");

        employees.forEach(System.out::println);
    }
}
