import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

class Student {
    int id;
    String name;
    String course;

    Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Course: " + course;
    }
}

public class StudentObjectMappingDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/java_lab";
        String username = "root";
        String password = "Rishika@2311";

        ArrayList<Student> students = new ArrayList<>();

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM students");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String course = rs.getString("course");

                Student student = new Student(id, name, course);
                students.add(student);
            }

            System.out.println("Student Records:");

            for (Student student : students) {
                System.out.println(student);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}