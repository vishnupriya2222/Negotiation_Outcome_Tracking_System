
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

/**
 * NegotiationService.java
 *
 * Handles recording of negotiations and business calculations.
 * Encapsulates the core business logic for the application.
 */
public class NegotiationService {

    private AgentService agentService;
    private CourseService courseService;

    // Dependeny Injection via Constructor
    public NegotiationService(AgentService agentService, CourseService courseService) {
        this.agentService = agentService;
        this.courseService = courseService;
    }

    /**
     * Records a new negotiation deal.
     * 
     * @param scanner user input scanner
     */
    public void recordNegotiation(Scanner scanner) {
        System.out.println("\n--- Record Negotiation Deal ---");

        // 1. Get Agent ID
        int agentId = -1;
        while (true) {
            System.out.print("Enter Agent ID: ");
            if (scanner.hasNextInt()) {
                agentId = scanner.nextInt();
                if (agentService.agentExists(agentId))
                    break;
                System.out.println("Error: Agent ID not found. Try again.");
            } else {
                System.out.println("Invalid input.");
                scanner.next();
            }
        }

        // 2. Get Course ID
        int courseId = -1;
        Double[] courseDetails = null; // [0] = Original, [1] = Cost
        while (true) {
            System.out.print("Enter Course ID: ");
            if (scanner.hasNextInt()) {
                courseId = scanner.nextInt();
                courseDetails = courseService.getCourseDetails(courseId);
                if (courseDetails != null)
                    break;
                System.out.println("Error: Course ID not found. Try again.");
            } else {
                System.out.println("Invalid input.");
                scanner.next();
            }
        }
        scanner.nextLine(); // consume newline

        // 3. Customer Details
        System.out.print("Enter Customer Name: ");
        String customerName = scanner.nextLine();

        System.out.print("Enter Customer Budget ($): ");
        double budget = scanner.nextDouble();

        System.out.print("Enter Discount Given ($): ");
        double discount = scanner.nextDouble();

        // 4. Calculations
        double originalPrice = courseDetails[0];
        double costPrice = courseDetails[1];

        double finalPrice = originalPrice - discount;
        double discountPercentage = (discount / originalPrice) * 100;
        double profitMargin = finalPrice - costPrice;

        // 5. Risk Detection
        System.out.println("\n--- Deal Analysis ---");
        System.out.printf("Original Price: $%.2f\n", originalPrice);
        System.out.printf("Final Price:    $%.2f\n", finalPrice);
        System.out.printf("Profit:         $%.2f\n", profitMargin);
        System.out.printf("Discount %%:     %.2f%%\n", discountPercentage);

        if (discountPercentage > 20.0) {
            System.out.println("!!! WARNING: High Revenue Risk Deal (>20% Discount) !!!");
        } else {
            System.out.println("status: Standard Deal");
        }

        // 6. Confirm and Save
        System.out.print("\nConfirm Record Deal? (y/n): ");
        String confirm = scanner.next();
        if (!confirm.equalsIgnoreCase("y")) {
            System.out.println("Deal cancelled.");
            return;
        }

        // 7. Database Insert
        String insertQuery = "INSERT INTO negotiations (agent_id, course_id, customer_name, customer_budget, discount_given, final_price, discount_percentage, profit_margin) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null)
                return;
            try (PreparedStatement stmt = conn.prepareStatement(insertQuery)) {

                stmt.setInt(1, agentId);
                stmt.setInt(2, courseId);
                stmt.setString(3, customerName);
                stmt.setDouble(4, budget);
                stmt.setDouble(5, discount);
                stmt.setDouble(6, finalPrice);
                stmt.setDouble(7, discountPercentage);
                stmt.setDouble(8, profitMargin);

                int rows = stmt.executeUpdate();
                if (rows > 0) {
                    System.out.println("Negotiation recorded successfully!");
                    // Update Agent Stats
                    updateAgentStats(agentId, finalPrice);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error saving negotiation: " + e.getMessage());
        }
    }

    /**
     * Updates the agent's total deals and total revenue.
     */
    private void updateAgentStats(int agentId, double revenueToAdd) {
        String updateQuery = "UPDATE sales_agent SET total_deals = total_deals + 1, total_revenue = total_revenue + ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null)
                return;
            try (PreparedStatement stmt = conn.prepareStatement(updateQuery)) {
                stmt.setDouble(1, revenueToAdd);
                stmt.setInt(2, agentId);
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            System.err.println("Error updating agent stats: " + e.getMessage());
        }
    }
}
