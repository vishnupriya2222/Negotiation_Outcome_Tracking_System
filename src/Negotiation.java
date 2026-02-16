
import java.sql.Timestamp;

/**
 * Negotiation.java
 *
 * Represents a sealed negotiation deal between an agent and a customer.
 * Contains calculated fields for analysis.
 */
public class Negotiation {
    private int id;
    private int agentId;
    private int courseId;
    private String customerName;
    private double customerBudget;
    private double discountGiven;
    private double finalPrice;
    private double discountPercentage;
    private double profitMargin;
    private Timestamp negotiationDate;

    // Default Constructor
    public Negotiation() {
    }

    // Constructor for creating a new negotiation
    public Negotiation(int agentId, int courseId, String customerName, double customerBudget, double discountGiven,
            double finalPrice, double discountPercentage, double profitMargin) {
        this.agentId = agentId;
        this.courseId = courseId;
        this.customerName = customerName;
        this.customerBudget = customerBudget;
        this.discountGiven = discountGiven;
        this.finalPrice = finalPrice;
        this.discountPercentage = discountPercentage;
        this.profitMargin = profitMargin;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAgentId() {
        return agentId;
    }

    public void setAgentId(int agentId) {
        this.agentId = agentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getCustomerBudget() {
        return customerBudget;
    }

    public void setCustomerBudget(double customerBudget) {
        this.customerBudget = customerBudget;
    }

    public double getDiscountGiven() {
        return discountGiven;
    }

    public void setDiscountGiven(double discountGiven) {
        this.discountGiven = discountGiven;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(double finalPrice) {
        this.finalPrice = finalPrice;
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    public void setDiscountPercentage(double discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    public double getProfitMargin() {
        return profitMargin;
    }

    public void setProfitMargin(double profitMargin) {
        this.profitMargin = profitMargin;
    }

    public Timestamp getNegotiationDate() {
        return negotiationDate;
    }

    public void setNegotiationDate(Timestamp negotiationDate) {
        this.negotiationDate = negotiationDate;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Agent: %d | Course: %d | Customer: %s | Budget: $%.2f | Discount: $%.2f (%.1f%%) | Final: $%.2f | Profit: $%.2f | Date: %s",
                id, agentId, courseId, customerName, customerBudget, discountGiven, discountPercentage, finalPrice,
                profitMargin, negotiationDate);
    }
}
