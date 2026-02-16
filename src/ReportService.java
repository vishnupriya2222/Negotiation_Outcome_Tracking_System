
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * ReportService.java
 *
 * Generates various business reports based on negotiation data.
 */
public class ReportService {

    /**
     * Report A: Agent Performance Report
     * Shows detailed metrics per agent.
     */
    public void generateAgentPerformanceReport() {
        System.out.println("\n--- Agent Performance Report ---");
        String query = """
                SELECT a.name,
                       COUNT(n.id) as deals_closed,
                       SUM(n.final_price) as total_revenue,
                       AVG(n.discount_percentage) as avg_discount,
                       AVG(n.profit_margin) as avg_profit,
                       MAX(n.final_price) as highest_deal
                FROM sales_agent a
                LEFT JOIN negotiations n ON a.id = n.agent_id
                GROUP BY a.id, a.name
                """;

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null)
                return;
            try (PreparedStatement stmt = conn.prepareStatement(query);
                    ResultSet rs = stmt.executeQuery()) {

                System.out.printf("%-20s %-10s %-15s %-15s %-15s %-15s\n", "Agent Name", "Deals", "Revenue",
                        "Avg Discount",
                        "Avg Profit", "Top Deal");
                System.out.println(
                        "---------------------------------------------------------------------------------------------------------");

                while (rs.next()) {
                    String name = rs.getString("name");
                    int deals = rs.getInt("deals_closed");
                    double revenue = rs.getDouble("total_revenue");
                    double avgDiscount = rs.getDouble("avg_discount");
                    double avgProfit = rs.getDouble("avg_profit");
                    double maxDeal = rs.getDouble("highest_deal");

                    System.out.printf("%-20s %-10d $%-14.2f %.2f%%          $%-14.2f $%-14.2f\n",
                            name, deals, revenue, avgDiscount, avgProfit, maxDeal);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Report B: Revenue Impact Report
     * Shows total potential vs actual revenue and loss due to discounts.
     */
    public void generateRevenueImpactReport() {
        System.out.println("\n--- Revenue Impact Report ---");
        String query = """
                SELECT
                   SUM(c.original_price) as potential_revenue,
                   SUM(n.final_price) as actual_revenue,
                   SUM(n.discount_given) as total_lost,
                   AVG(n.discount_percentage) as avg_discount_all
                FROM negotiations n
                JOIN courses c ON n.course_id = c.id
                """;

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null)
                return;
            try (PreparedStatement stmt = conn.prepareStatement(query);
                    ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    double potential = rs.getDouble("potential_revenue");
                    double actual = rs.getDouble("actual_revenue");
                    double lost = rs.getDouble("total_lost");
                    double avgDiscount = rs.getDouble("avg_discount_all");

                    System.out.printf("Total Potential Revenue:  $%.2f\n", potential);
                    System.out.printf("Total Actual Revenue:     $%.2f\n", actual);
                    System.out.printf("Revenue Lost (Discounts): $%.2f\n", lost);
                    System.out.printf("Overall Avg Discount:     %.2f%%\n", avgDiscount);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Report C: Top Negotiator Report
     * Highlights best performers.
     */
    public void generateTopNegotiatorReport() {
        System.out.println("\n--- Top Negotiator Report ---");

        // 1. Highest Revenue Agent
        String topRevenueQuery = "SELECT name, total_revenue FROM sales_agent ORDER BY total_revenue DESC LIMIT 1";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null)
                return;
            try (PreparedStatement stmt = conn.prepareStatement(topRevenueQuery);
                    ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    System.out.printf("Top Revenue Generator: %s ($%.2f)\n", rs.getString("name"),
                            rs.getDouble("total_revenue"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // 2. Lowest Average Discount Agent (Best Negotiator usually gives least
        // discount)
        String lowestDiscountQuery = """
                SELECT a.name, AVG(n.discount_percentage) as avg_disc
                FROM sales_agent a
                JOIN negotiations n ON a.id = n.agent_id
                GROUP BY a.id, a.name
                ORDER BY avg_disc ASC LIMIT 1
                """;

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null)
                return;
            try (PreparedStatement stmt = conn.prepareStatement(lowestDiscountQuery);
                    ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    System.out.printf("Best Negotiator (Lowest Disc.): %s (%.2f%%)\n", rs.getString("name"),
                            rs.getDouble("avg_disc"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // 3. Highest Profit Margin Agent
        String highestProfitQuery = """
                SELECT a.name, AVG(n.profit_margin) as avg_prof
                FROM sales_agent a
                JOIN negotiations n ON a.id = n.agent_id
                GROUP BY a.id, a.name
                ORDER BY avg_prof DESC LIMIT 1
                """;

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null)
                return;
            try (PreparedStatement stmt = conn.prepareStatement(highestProfitQuery);
                    ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    System.out.printf("Highest Profit Margin Agent: %s ($%.2f avg)\n", rs.getString("name"),
                            rs.getDouble("avg_prof"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
