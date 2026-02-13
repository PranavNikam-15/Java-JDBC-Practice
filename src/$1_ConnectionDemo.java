import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class $1_ConnectionDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/testDb";
    private static final String username = "root";
    private static final String password = "Pranav@15";

    public static void main(String[] args){

        Connection con = null;
        try{
            con = DriverManager.getConnection(URL, username, password);
            System.out.println("Connected to DB!");
        } catch (SQLException e){
            System.out.println("Error : " + e.getMessage());
        } finally {
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
                System.out.println("Failed to close connection: " + e.getMessage());
            }
        }


        // try (Connection con = ...)
        // Automatically closes the connection at the end
        try (Connection conDB = DriverManager.getConnection(URL, username, password)) {
            System.out.println("Connected to DB!");
        } catch (SQLException e){
            System.out.println("Error : " + e.getMessage());
        }

    }
}
