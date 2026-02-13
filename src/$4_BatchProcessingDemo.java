import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import  java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class $4_BatchProcessingDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/testDb";
    private static final String USER = "root";
    private static final String PASSWORD = "Pranav@15";

    public static void main(String[] args) {

        String insertQuery = "INSERT INTO batch(name, marks) VALUES(?, ?)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = con.createStatement();
             PreparedStatement pstmt = con.prepareStatement(insertQuery)) {

            // Batch with Statement
            stmt.addBatch("INSERT INTO batch(name, marks) VALUES('Pranav Nikam', 8)");
            stmt.addBatch("INSERT INTO batch(name, marks) VALUES('Ketan Kumar', 7)");
            stmt.addBatch("INSERT INTO batch(name, marks) VALUES('Ruchir Nikam', 9)");
            stmt.executeBatch();
            System.out.println("Statement batch executed successfully!");

            // Batch with PreparedStatement
            pstmt.setString(1, "Shiv Kumar");
            pstmt.setInt(2, 7);
            pstmt.addBatch();

            pstmt.setString(1, "Babu Bhaiya");
            pstmt.setInt(2, 10);
            pstmt.addBatch();

            pstmt.executeBatch();
            System.out.println("PreparedStatement batch executed successfully!");

            // Fetch all data
            ResultSet rs = stmt.executeQuery("SELECT * FROM batch");
            while (rs.next()) {
                System.out.println("\nStudent : " + rs.getInt("id"));
                System.out.println("Name : " + rs.getString("name"));
                System.out.println("Marks : " + rs.getInt("marks"));
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
