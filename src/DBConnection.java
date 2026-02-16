
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection.java
 *
 * Provides a centralized method for connecting to the MySQL database.
 * This class follows the Singleton pattern principle for simplicity or just a
 * static utility.
 */
public class DBConnection {

    // Database Configuration - Change these values as per your local setup
    private static final String URL = "jdbc:mysql://localhost:3308/negotiation_db";
    private static final String USER = "root";
    private static final String PASSWORD = "1234"; // TODO: Replace with your actual MySQL password

    /**
     * Establishes a connection to the database.
     * 
     * @return Connection object if successful, null otherwise.
     */
    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establish Connection
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            // System.out.println("Database Connected Successfully!");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found. Please add the MySQL Connector JAR to your classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Connection Failed | " + e.getMessage());
            e.printStackTrace();
        }
        return connection;
    }
}
