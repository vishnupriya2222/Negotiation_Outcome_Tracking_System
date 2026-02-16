
/**
 * Course.java
 *
 * Represents a Course entity with pricing details.
 */
public class Course {
    private int id;
    private String courseName;
    private double originalPrice;
    private double costPrice; // The cost to deliver the course

    // Constructors
    public Course() {
    }

    public Course(int id, String courseName, double originalPrice, double costPrice) {
        this.id = id;
        this.courseName = courseName;
        this.originalPrice = originalPrice;
        this.costPrice = costPrice;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public double getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(double originalPrice) {
        this.originalPrice = originalPrice;
    }

    public double getCostPrice() {
        return costPrice;
    }

    public void setCostPrice(double costPrice) {
        this.costPrice = costPrice;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Course: %s | Original Price: $%.2f | Cost: $%.2f",
                id, courseName, originalPrice, costPrice);
    }
}
