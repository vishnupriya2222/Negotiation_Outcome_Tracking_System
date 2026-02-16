
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

/**
 * CourseService.java
 *
 * Handles operations related to Courses: Adding and Viewing courses.
 */
public class CourseService {

    /**
     * Adds a new course to the database.
     * 
     * @param scanner Scanner object to read user input.
     */
    public void addCourse(Scanner scanner) {
        System.out.println("\n--- Add New Course ---");
        System.out.print("Enter Course Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Original Price ($): ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid numeric input!");
            scanner.nextLine(); // Clear buffer
            return;
        }
        double originalPrice = scanner.nextDouble();

        System.out.print("Enter Cost Price ($): ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid numeric input!");
            scanner.nextLine(); // Clear buffer
            return;
        }
        double costPrice = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        String query = "INSERT INTO courses (course_name, original_price, cost_price) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null)
                return;
            try (PreparedStatement stmt = conn.prepareStatement(query)) {

                stmt.setString(1, name);
                stmt.setDouble(2, originalPrice);
                stmt.setDouble(3, costPrice);

                int rows = stmt.executeUpdate();
                if (rows > 0) {
                    System.out.println("Course added successfully!");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error adding course: " + e.getMessage());
        }
    }

    /**
     * Displays all courses available.
     */
    public void viewCourses() {
        System.out.println("\n--- List of Courses ---");
        String query = "SELECT * FROM courses";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null)
                return;
            try (PreparedStatement stmt = conn.prepareStatement(query);
                    ResultSet rs = stmt.executeQuery()) {

                // Header
                System.out.printf("%-5s %-30s %-15s %-15s\n", "ID", "Course Name", "Original Price", "Cost Price");
                System.out.println("--------------------------------------------------------------------------");

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("course_name");
                    double originalPrice = rs.getDouble("original_price");
                    double costPrice = rs.getDouble("cost_price");

                    System.out.printf("%-5d %-30s $%-14.2f $%-14.2f\n", id, name, originalPrice, costPrice);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving courses: " + e.getMessage());
        }
    }

    /**
     * Retrieves course details (price, cost) by ID.
     * 
     * @param courseId The course ID.
     * @return Double[2] {originalPrice, costPrice} or null if not found.
     */
    public Double[] getCourseDetails(int courseId) {
        String query = "SELECT original_price, cost_price FROM courses WHERE id = ?";
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null)
                return null;
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, courseId);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        return new Double[] { rs.getDouble("original_price"), rs.getDouble("cost_price") };
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Not found
    }
}
