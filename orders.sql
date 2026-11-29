CREATE DATABASE IF NOT EXISTS college_db;
USE college_db;

CREATE TABLE IF NOT EXISTS orders (
    order_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    product_name VARCHAR(100),
    total_amount DOUBLE,
    order_status VARCHAR(30)
);

INSERT INTO orders (order_id, customer_name, product_name, total_amount, order_status) VALUES
(101, 'Arun', 'Laptop', 65000, 'Pending'),
(102, 'Priya', 'Headphones', 2500, 'Processed'),
(103, 'Rahul', 'Keyboard', 1500, 'Pending');
