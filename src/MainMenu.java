
import java.util.Scanner;

/**
 * MainMenu.java
 *
 * The entry point of the Negotiation Outcome Tracking System.
 * Displays the main menu and handles user navigation.
 */
public class MainMenu {

    private static final Scanner scanner = new Scanner(System.in);

    // Service Instances
    private static final AgentService agentService = new AgentService();
    private static final CourseService courseService = new CourseService();
    // NegotiationService depends on AgentService and CourseService
    private static final NegotiationService negotiationService = new NegotiationService(agentService, courseService);
    private static final ReportService reportService = new ReportService();

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("   Negotiation Outcome Tracking System (NOTS) ");
        System.out.println("==============================================");

        boolean exit = false;
        while (!exit) {
            printMainMenu();
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1 -> handleAgentMenu();
                    case 2 -> handleCourseMenu();
                    case 3 -> negotiationService.recordNegotiation(scanner);
                    case 4 -> handleReportMenu();
                    case 5 -> {
                        System.out.println("Exiting System. Goodbye!");
                        exit = true;
                    }
                    default -> System.out.println("Invalid option. Please try again.");
                }
            } else {
                System.out.println("Please enter a valid number.");
                scanner.next(); // Clear invalid input
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Manage Sales Agents");
        System.out.println("2. Manage Courses");
        System.out.println("3. Record Negotiation Deal");
        System.out.println("4. View Reports");
        System.out.println("5. Exit");
        System.out.print("Select Option: ");
    }

    private static void handleAgentMenu() {
        System.out.println("\n--- Agent Management ---");
        System.out.println("1. Add New Agent");
        System.out.println("2. View All Agents");
        System.out.println("3. Back to Main Menu");
        System.out.print("Select Option: ");

        if (scanner.hasNextInt()) {
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1 -> agentService.addAgent(scanner);
                case 2 -> agentService.viewAgents();
                case 3 -> {
                } // Do nothing, return
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void handleCourseMenu() {
        System.out.println("\n--- Course Management ---");
        System.out.println("1. Add New Course");
        System.out.println("2. View Course List");
        System.out.println("3. Back to Main Menu");
        System.out.print("Select Option: ");

        if (scanner.hasNextInt()) {
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1 -> courseService.addCourse(scanner);
                case 2 -> courseService.viewCourses();
                case 3 -> {
                } // Return
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void handleReportMenu() {
        System.out.println("\n--- Reports Dashboard ---");
        System.out.println("1. Agent Performance Report");
        System.out.println("2. Revenue Impact Report");
        System.out.println("3. Top Negotiator Report");
        System.out.println("4. Back to Main Menu");
        System.out.print("Select Option: ");

        if (scanner.hasNextInt()) {
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1 -> reportService.generateAgentPerformanceReport();
                case 2 -> reportService.generateRevenueImpactReport();
                case 3 -> reportService.generateTopNegotiatorReport();
                case 4 -> {
                } // Return
                default -> System.out.println("Invalid option.");
            }
        }
    }
}
