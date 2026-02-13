import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import  java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class $3_PreparedStatementDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/testDB";
    private static final String USER = "root";
    private static final String PASSWORD = "Pranav@15";

    public static void insertData(PreparedStatement pstmt) {
        try {
            int rows = pstmt.executeUpdate();
            System.out.println(rows + " row(s) inserted!\n");
        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    public static void getData(Statement stmt, String query) {
        try {
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                System.out.println("\nStudent : " + id);
                System.out.println("Name : " + name);
                System.out.println("Email : " + email);
            }
        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            // Prepare statement
            String insertQuery = "INSERT INTO students(name, email) VALUES (?, ?)";
            PreparedStatement pstmt = con.prepareStatement(insertQuery);

            // Insert 1st student
            pstmt.setString(1, "Pranav Nikam");
            pstmt.setString(2, "pranav.nikam@gmail.com");
            insertData(pstmt);

            // Insert 2nd student
            pstmt.setString(1, "Ketan Veer");
            pstmt.setString(2, "ketan.veer@gmail.com");
            insertData(pstmt);

            // Insert 3rd student
            pstmt.setString(1, "Babu Bhaiya");
            pstmt.setString(2, "babu.bhaiya@gmail.com");
            insertData(pstmt);

            // Fetch all students
            Statement stmt = con.createStatement();
            String selectQuery = "SELECT * FROM students";
            getData(stmt, selectQuery);

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}