CREATE DATABASE electricity_db;
USE electricity_db;
CREATE TABLE bills (
    id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id VARCHAR(50),
    customer_name VARCHAR(100),
    units_consumed INT,
    bill_amount DECIMAL(10,2)
);
