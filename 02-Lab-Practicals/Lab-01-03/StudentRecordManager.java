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

    public String toString() {
        return "Roll No: " + rollNo + ", Name: " + name + ", Marks: " + marks;
    }
}

public class StudentRecordManager {
    static ArrayList<Student> students = new ArrayList<>();
    static HashSet<Integer> studentIds = new HashSet<>();
    static HashSet<String> studentNames = new HashSet<>();
    static HashMap<Integer, Student> studentMap = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    static void addStudent() {
        System.out.print("Enter roll number: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (studentIds.contains(id)) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter name: ");
        String name = sc.nextLine().trim();

        if (studentNames.contains(name.toLowerCase())) {
            System.out.println("Student name already exists!");
            return;
        }

        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();

        Student s = new Student(id, name, marks);
        students.add(s);
        studentIds.add(id);
        studentNames.add(name.toLowerCase());
        studentMap.put(id, s);

        System.out.println("Student added successfully.");
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    static void searchStudent() {
        System.out.print("Enter roll number to search: ");
        int id = sc.nextInt();
        Student s = studentMap.get(id);

        System.out.println(s != null ? s : "Student not found.");
    }

    static void updateStudent() {
        System.out.print("Enter roll number to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student s = studentMap.get(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new name: ");
        String newName = sc.nextLine().trim();

        if (!newName.equalsIgnoreCase(s.name)
                && studentNames.contains(newName.toLowerCase())) {
            System.out.println("This name is already used.");
            return;
        }

        System.out.print("Enter new marks: ");
        double newMarks = sc.nextDouble();

        studentNames.remove(s.name.toLowerCase());
        s.name = newName;
        s.marks = newMarks;
        studentNames.add(newName.toLowerCase());

        System.out.println("Student updated successfully.");
    }

    static void deleteStudent() {
        System.out.print("Enter roll number to delete: ");
        int id = sc.nextInt();

        Student s = studentMap.remove(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(s);
        studentIds.remove(id);
        studentNames.remove(s.name.toLowerCase());

        System.out.println("Student deleted successfully.");
    }

    static void sortByMarks() {
        students.sort(Comparator.comparingDouble(s -> s.marks));
        System.out.println("Students sorted by marks (ascending):");
        displayStudents();
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== STUDENT RECORD MANAGER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort by Marks");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: displayStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6: sortByMarks(); break;
                case 7: System.out.println("Exiting application."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 7);

        sc.close();
    }
}
