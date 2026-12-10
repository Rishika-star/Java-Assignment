
import java.util.*;

class Student {
    int rollNo;
    String name;
    double marks;

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(
            "Roll No: " + rollNo +
            ", Name: " + name +
            ", Marks: " + marks
        );
    }
}

public class Main {

    static ArrayList<Student> students = new ArrayList<>();

    static HashSet<Integer> rollNumbers = new HashSet<>();

    static HashSet<String> names = new HashSet<>();

    static HashMap<Integer, Student> studentMap = new HashMap<>();

    // 1. Add Student
    static void addStudent(int rollNo, String name, double marks) {

        if (rollNumbers.contains(rollNo) || names.contains(name)) {
            System.out.println("Duplicate Roll Number or Name!");
            return;
        }

        Student s = new Student(rollNo, name, marks);

        students.add(s);
        rollNumbers.add(rollNo);
        names.add(name);
        studentMap.put(rollNo, s);

        System.out.println("Student added successfully!");
    }

    // 2. Display Students
    static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // 3. Search Student by Roll Number
    static void searchStudent(int rollNo) {

        Student s = studentMap.get(rollNo);

        if (s != null) {
            s.display();
        } else {
            System.out.println("Student not found!");
        }
    }

    // 4. Update Student
    static void updateStudent(int rollNo, String newName, double newMarks) {

        Student s = studentMap.get(rollNo);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        if (!s.name.equals(newName) && names.contains(newName)) {
            System.out.println("Name already exists!");
            return;
        }

        names.remove(s.name);
        s.name = newName;
        s.marks = newMarks;
        names.add(newName);

        System.out.println("Student updated successfully!");
    }

    // 5. Delete Student
    static void deleteStudent(int rollNo) {

        Student s = studentMap.get(rollNo);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        students.remove(s);
        rollNumbers.remove(rollNo);
        names.remove(s.name);
        studentMap.remove(rollNo);

        System.out.println("Student deleted successfully!");
    }

    // 6. Sort Students by Marks
    static void sortStudents() {

        students.sort(
            Comparator.comparingDouble(s -> s.marks)
        );

        System.out.println("Students sorted by marks:");

        displayStudents();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n--- STUDENT RECORD MANAGER ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort by Marks");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    addStudent(roll, name, marks);
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    System.out.print("Enter Roll Number: ");
                    searchStudent(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Roll Number: ");
                    int updateRoll = sc.nextInt();

                    System.out.print("Enter New Name: ");
                    String newName = sc.next();

                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();

                    updateStudent(updateRoll, newName, newMarks);
                    break;

                case 5:
                    System.out.print("Enter Roll Number: ");
                    deleteStudent(sc.nextInt());
                    break;

                case 6:
                    sortStudents();
                    break;

                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
