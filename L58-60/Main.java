
import java.io.*;
import java.util.*;

// Generic Box Class
class Box<T> {

    private T value;

    public void store(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}

// Student Class
class Student {

    private int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + marks;
    }
}

public class Main {

    // Read and validate CSV records
    public static ArrayList<Student> readStudents(String fileName) {

        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader br =
                 new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = br.readLine()) != null) {

                try {
                    String[] data = line.split(",");

                    if (data.length != 3) {
                        throw new IllegalArgumentException(
                            "Invalid number of fields"
                        );
                    }

                    int id = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    double marks = Double.parseDouble(data[2].trim());

                    if (id <= 0 || name.isEmpty()
                            || marks < 0 || marks > 100) {
                        throw new IllegalArgumentException(
                            "Invalid student data"
                        );
                    }

                    // Check duplicate IDs
                    boolean duplicate = students.stream()
                            .anyMatch(s -> s.getId() == id);

                    if (duplicate) {
                        throw new IllegalArgumentException(
                            "Duplicate student ID"
                        );
                    }

                    students.add(new Student(id, name, marks));

                } catch (IllegalArgumentException e) {
                    System.out.println(
                        "Skipping invalid record: " + line
                        + " | Reason: " + e.getMessage()
                    );
                }
            }

        } catch (IOException e) {
            System.out.println("File reading error: " + e.getMessage());
        }

        return students;
    }

    // Display students
    public static void displayStudents(ArrayList<Student> students) {

        System.out.println("\nID | Name | Marks");

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Search student by ID
    public static Student searchStudent(
            ArrayList<Student> students, int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    // Update student marks
    public static void updateStudent(
            ArrayList<Student> students, int id, double newMarks) {

        if (newMarks < 0 || newMarks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        Student student = searchStudent(students, id);

        if (student != null) {
            student.setMarks(newMarks);
            System.out.println("Student record updated!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // Write updated records to another file
    public static void writeStudents(
            ArrayList<Student> students, String fileName) {

        try (BufferedWriter bw =
                 new BufferedWriter(new FileWriter(fileName))) {

            for (Student s : students) {

                String record = s.getId() + ","
                        + s.getName() + ","
                        + s.getMarks();

                bw.write(record);
                bw.newLine();
            }

            System.out.println(
                "\nUpdated records saved in " + fileName
            );

        } catch (IOException e) {
            System.out.println("File writing error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        // PART 1: Demonstrate Generics

        System.out.println("===== GENERICS DEMONSTRATION =====");

        // Box storing String
        Box<String> stringBox = new Box<>();
        stringBox.store("Hello Java");
        System.out.println("String Box: " + stringBox.get());

        // Box storing Integer
        Box<Integer> integerBox = new Box<>();
        integerBox.store(100);
        System.out.println("Integer Box: " + integerBox.get());

        // Box storing Student
        Box<Student> studentBox = new Box<>();
        studentBox.store(new Student(101, "Aman", 85));
        System.out.println("Student Box: " + studentBox.get());

        // PART 2: File Handling

        System.out.println("\n===== STUDENT FILE HANDLING =====");

        ArrayList<Student> students =
                readStudents("students.csv");

        System.out.println("\nOriginal Student Records:");
        displayStudents(students);

        Scanner sc = new Scanner(System.in);

        // Search Student
        System.out.print("\nEnter Student ID to search: ");
        int searchId = sc.nextInt();

        Student found = searchStudent(students, searchId);

        if (found != null) {
            System.out.println("Student Found: " + found);
        } else {
            System.out.println("Student Not Found!");
        }

        // Update Student
        System.out.print("\nEnter Student ID to update: ");
        int updateId = sc.nextInt();

        System.out.print("Enter New Marks: ");
        double newMarks = sc.nextDouble();

        updateStudent(students, updateId, newMarks);

        // Display Updated Records
        System.out.println("\nUpdated Student Records:");
        displayStudents(students);

        // Save to another file
        writeStudents(students, "updated_students.csv");

        sc.close();
    }
}
