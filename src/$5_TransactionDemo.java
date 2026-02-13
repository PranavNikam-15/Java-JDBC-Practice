import java.sql.DriverManager;
import java.sql.Connection;
import  java.sql.PreparedStatement;
import java.sql.SQLException;

public class $5_TransactionDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/testDB";
    private static final String USER = "root";
    private static final String PASSWORD = "Pranav@15";

    public static void main(String[] args) {

        Connection con = null;
        try {
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            con.setAutoCommit(false);

            String query1 = "INSERT INTO students(name, email) VALUES (?, ?)";
            String query2 = "INSERT INTO students(name, email) VALUES (?, ?)";

            PreparedStatement pstmt1 = con.prepareStatement(query1);
            pstmt1.setString(1, "Viraj Patil");
            pstmt1.setString(2, "viraj.patil@gmail.com");
            pstmt1.executeUpdate();

            PreparedStatement pstmt2 = con.prepareStatement(query2);
            pstmt2.setString(1, "Sanchit Nikam");
            pstmt2.setString(2, "sanchit.nikam@gmail.com");

            // error for rollback demo
            int error = 10 / 0;

            pstmt2.executeUpdate();

            // Commit if all queries succeed
            con.commit();
            System.out.println("Transaction committed successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            try {
                if (con != null) {
                    con.rollback();
                    System.out.println("Transaction rolled back due to error.");
                }
            } catch (SQLException ex) {
                System.out.println("Rollback failed: " + ex.getMessage());
            }
        } finally {
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
                System.out.println("Failed to close connection: " + e.getMessage());
            }
        }
    }
}
