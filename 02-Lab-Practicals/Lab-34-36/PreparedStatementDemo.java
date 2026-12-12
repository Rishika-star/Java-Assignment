import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PreparedStatementDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/java_lab";
        String username = "root";
        String password = "Rishika@2311";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String sql = "INSERT INTO students (id, name, course) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 3);
            ps.setString(2, "Rahul");
            ps.setString(3, "Java Programming");

            int rows = ps.executeUpdate();
            System.out.println("Rows inserted: " + rows);

            String query = "SELECT * FROM students WHERE id = ?";
            PreparedStatement search = con.prepareStatement(query);

            search.setInt(1, 3);

            ResultSet rs = search.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getString("course")
                );
            }

            rs.close();
            search.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}