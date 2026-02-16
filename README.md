# Negotiation Outcome Tracking System

## Project Overview
This is a console-based Java application designed to simulate a Business Development negotiation environment. It allows sales agents to negotiate course prices with customers, tracks the outcomes, and provides detailed analytical reports on performance and revenue impact.

### Key Features
- **Sales Agent Management**: Add and track agents.
- **Course Management**: Manage course pricing and costs.
- **Negotiation Tracking**: Record deals with automatic calculations for discounts and profit margins.
- **Risk Detection**: Automated flagging of deals with high discounts (>20%).
- **Comprehensive Reports**: Performance, revenue impact, and top negotiator analysis.

---

## Folder Structure

```
Negotiation_Outcome_Tracking_System/
│
├── database_setup.sql       # SQL script to create database and tables
├── README.md                # Project documentation
│
└── src/                     # Source Code Directory
    ├── MainMenu.java        # Entry point (Main Class)
    ├── DBConnection.java    # JDBC Connection handling
    ├── SalesAgent.java      # Agent Model
    ├── Course.java          # Course Model
    ├── Negotiation.java     # Negotiation Model
    ├── AgentService.java    # Agent Business Logic
    ├── CourseService.java   # Course Business Logic
    ├── NegotiationService.java # Core Negotiation Logic
    └── ReportService.java   # Report Generation Logic
```

---

## 2. Database Setup (MySQL)

1.  **Install MySQL**: Ensure you have MySQL Server installed and running.
2.  **Create Database**:
    Open your MySQL Workbench or Command Line and run the script provided in `database_setup.sql`.
    
    ```sql
    source /path/to/database_setup.sql;
    ```
    
    *Alternatively, copy-paste the content of `database_setup.sql` into your SQL editor and execute it.*

3.  **Configure Connection**:
    - Open `src/DBConnection.java`.
    - Update the `USER` and `PASSWORD` constants with your MySQL credentials.
    
    ```java
    private static final String USER = "root";
    private static final String PASSWORD = "YOUR_PASSWORD"; 
    ```

---

## 3. How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher (Recommended: JDK 17+).
- MySQL JDBC Driver (`mysql-connector-j-8.x.x.jar`).

### Steps
1.  **Compile the Code**:
    Open a terminal in the project root folder.
    ```bash
    javac -d bin -cp ".;mysql-connector-j-8.x.x.jar" src/*.java
    ```
    *(Note: Replace `mysql-connector-j-8.x.x.jar` with the actual path to your connector jar. If you don't have it, download it from MySQL website).*

2.  **Run the Application**:
    ```bash
    java -cp "bin;mysql-connector-j-8.x.x.jar" MainMenu
    ```

---

## 4. Sample Console Interaction

```text
==============================================
   Negotiation Outcome Tracking System (NOTS) 
==============================================

--- MAIN MENU ---
1. Manage Sales Agents
2. Manage Courses
3. Record Negotiation Deal
4. View Reports
5. Exit
Select Option: 3

--- Record Negotiation Deal ---
Enter Agent ID: 1
Enter Course ID: 2
Enter Customer Name: Alice Tech
Enter Customer Budget ($): 750
Enter Discount Given ($): 50

--- Deal Analysis ---
Original Price: $800.00
Final Price:    $750.00
Profit:         $400.00
Discount %:     6.25%
status: Standard Deal

Confirm Record Deal? (y/n): y
Negotiation recorded successfully!
```

---

## 5. Interview Explanation Section

### Q1: Why did you use `PreparedStatement`?
**Answer:** I used `PreparedStatement` instead of regular `Statement` to prevent **SQL Injection** attacks. It pre-compiles the SQL query, separating the code from the data, ensuring that user input (like names or budgets) is treated strictly as data and not executable code. It also improves performance for repeated queries.

### Q2: Explain the Project Architecture.
**Answer:** The project follows a **Modular Layered Architecture**:
- **Model Layer** (`SalesAgent`, `Course`, `Negotiation`): Plain Java Objects (POJOs) representing database entities.
- **Service Layer** (`AgentService`, `NegotiationService`, etc.): Contains the business logic and handles data processing.
- **Data Access**: Embedded within the Service layer via `DBConnection` and JDBC calls.
- **Presentation Layer** (`MainMenu`): Handles user interaction via the console.
This separation of concerns makes the code clean, maintainable, and scalable.

### Q3: How do you handle High Risk Deals?
**Answer:** In the `NegotiationService`, before finalizing a deal, the system calculates the discount percentage:
`discountPercentage = (discount / originalPrice) * 100`
If this value exceeds 20%, a warning is displayed to the user ("High Revenue Risk Deal"). This logic is encapsulated in the service layer to ensure business rules are consistently applied.

### Q4: Why Singleton for DBConnection?
**Answer:** Use of specific connection management ensures we don't create multiple unnecessary expensive connection objects. `DBConnection` provides a centralized static access point (`getConnection()`) to manage the driver loading and connection URL, simplifying maintenance.
