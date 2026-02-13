import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class $2_StatementDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/testDb";
    private static final String username = "root";
    private static final String password = "Pranav@15";

    public static void insertData(Statement stmt, String query){
        try {
            int rows = stmt.executeUpdate(query);
            System.out.println(rows + " row(s) inserted!\n");
        } catch (SQLException e){
            System.out.println("Error : " + e.getMessage());
        }
    }

    public static void getData(Statement stmt, String query){
        try {
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()){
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

             // Create Connection
        try (Connection con = DriverManager.getConnection(URL, username, password)) {
            System.out.println("Connection Successful!");

            // Create Statement
            Statement stmt = con.createStatement();

            // Queries
            String query1 = "INSERT INTO students(name, email) VALUES('Pranav Nikam', 'pranav.nikam@gmail.com')";
            String query2 = "INSERT INTO students(name, email) VALUES('Ketan Veer', 'ketan.veer@gmail.com')";
            String query3 = "INSERT INTO students(name, email) VALUES('Babu Bhaiya', 'babu.bhaiya@gmail.com')";

            // Insert Data
            insertData(stmt, query1);
            insertData(stmt, query2);
            insertData(stmt, query3);

            // Get all students
            String query4 = "SELECT * FROM students";
            getData(stmt, query4);

        } catch(SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}