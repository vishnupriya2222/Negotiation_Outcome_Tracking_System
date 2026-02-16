
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.Scanner;

/**
 * AgentService.java
 *
 * Handles operations related to Sales Agents: Adding and Viewing agents.
 * 
 * Uses PreparedStatements for security against SQL Injection.
 */
public class AgentService {

    /**
     * Adds a new sales agent to the database.
     * 
     * @param scanner Scanner object to read user input.
     */
    public void addAgent(Scanner scanner) {
        System.out.println("\n--- Add New Sales Agent ---");
        System.out.print("Enter Agent Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Experience Level (Junior/Mid/Senior): ");
        String level = scanner.nextLine();

        String query = "INSERT INTO sales_agent (name, email, experience_level) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null)
                return;
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setString(1, name);
                stmt.setString(2, email);
                stmt.setString(3, level);

                int rows = stmt.executeUpdate();
                if (rows > 0) {
                    System.out.println("Sales Agent added successfully!");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error adding agent: " + e.getMessage());
        }
    }

    /**
     * Displays all sales agents currently in the database.
     */
    public void viewAgents() {
        System.out.println("\n--- List of Sales Agents ---");
        String query = "SELECT * FROM sales_agent";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null)
                return;

            try (PreparedStatement stmt = conn.prepareStatement(query);
                    ResultSet rs = stmt.executeQuery()) {

                // Header
                System.out.printf("%-5s %-20s %-25s %-15s %-10s %-15s\n", "ID", "Name", "Email", "Experience", "Deals",
                        "Total Revenue");
                System.out.println(
                        "-----------------------------------------------------------------------------------------------");

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String email = rs.getString("email");
                    String level = rs.getString("experience_level");
                    int deals = rs.getInt("total_deals");
                    double revenue = rs.getDouble("total_revenue");

                    System.out.printf("%-5d %-20s %-25s %-15s %-10d $%-14.2f\n", id, name, email, level, deals,
                            revenue);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving agents: " + e.getMessage());
        }
    }

    /**
     * Checks if an agent exists by ID.
     * 
     * @param agentId The ID to check.
     * @return true if exists, false otherwise.
     */
    public boolean agentExists(int agentId) {
        String query = "SELECT id FROM sales_agent WHERE id = ?";
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null)
                return false;
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, agentId);
                try (ResultSet rs = stmt.executeQuery()) {
                    return rs.next();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
