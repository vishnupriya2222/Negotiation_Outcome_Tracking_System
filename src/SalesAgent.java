
/**
 * Agent.java
 *
 * Represents a Sales Agent entity with basic details.
 */
public class SalesAgent {
    private int id;
    private String name;
    private String email;
    private String experienceLevel;
    private int totalDeals;
    private double totalRevenue; // Revenue from deals closed

    // No-Argument Constructor
    public SalesAgent() {
    }

    // Constructor with all fields
    public SalesAgent(int id, String name, String email, String experienceLevel, int totalDeals, double totalRevenue) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.experienceLevel = experienceLevel;
        this.totalDeals = totalDeals;
        this.totalRevenue = totalRevenue;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getExperienceLevel() {
        return experienceLevel;
    }

    public void setExperienceLevel(String experienceLevel) {
        this.experienceLevel = experienceLevel;
    }

    public int getTotalDeals() {
        return totalDeals;
    }

    public void setTotalDeals(int totalDeals) {
        this.totalDeals = totalDeals;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Email: %s | Experience: %s | Deals: %d | Revenue: $%.2f",
                id, name, email, experienceLevel, totalDeals, totalRevenue);
    }
}
