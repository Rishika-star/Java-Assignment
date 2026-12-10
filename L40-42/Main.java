
import java.sql.*;
import java.util.ArrayList;

// Student class
class Student {

    int id;
    String name;
    String course;
    double marks;

    Student(int id, String name, String course, double marks) {

        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    // Display student details
    public void display() {

        System.out.println(
            "ID: " + id +
            " | Name: " + name +
            " | Course: " + course +
            " | Marks: " + marks
        );
    }
}

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "YOUR_PASSWORD";

        // ArrayList to store Student objects
        ArrayList<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM Student";

        try (
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(sql)
        ) {

            System.out.println("Database Connected Successfully!");

            // Process ResultSet
            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String course = rs.getString("course");
                double marks = rs.getDouble("marks");

                // Create Student object for each row
                Student student =
                    new Student(id, name, course, marks);

                // Store object in ArrayList
                students.add(student);
            }

            // Display records from ArrayList
            System.out.println("\n===== STUDENT RECORDS =====");

            for (Student s : students) {
                s.display();
            }

            System.out.println(
                "\nTotal Students: " + students.size()
            );

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
