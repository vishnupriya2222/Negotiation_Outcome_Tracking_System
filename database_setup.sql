-- Database Creation
CREATE DATABASE IF NOT EXISTS negotiation_db;
USE negotiation_db;

-- Table: sales_agent
CREATE TABLE IF NOT EXISTS sales_agent (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    experience_level VARCHAR(50) NOT NULL,
    total_deals INT DEFAULT 0,
    total_revenue DOUBLE DEFAULT 0.0
);

-- Table: courses
CREATE TABLE IF NOT EXISTS courses (
    id INT PRIMARY KEY AUTO_INCREMENT,
    course_name VARCHAR(100) NOT NULL,
    original_price DOUBLE NOT NULL,
    cost_price DOUBLE NOT NULL
);

-- Table: negotiations
CREATE TABLE IF NOT EXISTS negotiations (
    id INT PRIMARY KEY AUTO_INCREMENT,
    agent_id INT,
    course_id INT,
    customer_name VARCHAR(100) NOT NULL,
    customer_budget DOUBLE NOT NULL,
    discount_given DOUBLE NOT NULL,
    final_price DOUBLE NOT NULL,
    discount_percentage DOUBLE NOT NULL,
    profit_margin DOUBLE NOT NULL,
    negotiation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (agent_id) REFERENCES sales_agent(id),
    FOREIGN KEY (course_id) REFERENCES courses(id)
);

-- Sample Data Injection (Optional)
INSERT INTO sales_agent (name, email, experience_level) VALUES 
('John Doe', 'john@example.com', 'Senior'),
('Jane Smith', 'jane@example.com', 'Junior');

INSERT INTO courses (course_name, original_price, cost_price) VALUES 
('Java Masterclass', 500.00, 200.00),
('Data Science Pro', 800.00, 350.00);
