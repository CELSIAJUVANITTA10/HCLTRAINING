
-- =====================================================
-- DAY 20: E-COMMERCE SQL REPORTING
-- Database: ecommerce_day20
-- MySQL Version: 8.0
-- =====================================================

-- 1. CREATE DATABASE
CREATE DATABASE IF NOT EXISTS ecommerce_day20;
USE ecommerce_day20;

-- =====================================================
-- 2. CREATE TABLES
-- =====================================================

CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(50) NOT NULL
);

CREATE TABLE categories (
    category_id INT PRIMARY KEY,
    category_name VARCHAR(50) NOT NULL
);

CREATE TABLE suppliers (
    supplier_id INT PRIMARY KEY,
    supplier_name VARCHAR(50) NOT NULL
);

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(50) NOT NULL,
    manager_id INT,
    FOREIGN KEY (manager_id) REFERENCES employees(employee_id)
);

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(50) NOT NULL,
    category_id INT,
    supplier_id INT,
    FOREIGN KEY (category_id) REFERENCES categories(category_id),
    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id)
);

CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    total_amount DECIMAL(10,2),
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE order_items (
    order_id INT,
    product_id INT,
    quantity INT,
    unit_price DECIMAL(10,2),
    PRIMARY KEY (order_id, product_id),
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

-- =====================================================
-- 3. INSERT SAMPLE DATA
-- =====================================================

INSERT INTO customers VALUES
(1, 'Arun'),
(2, 'Priya'),
(3, 'Karthik'),
(4, 'Divya');

INSERT INTO categories VALUES
(1, 'Electronics'),
(2, 'Clothing'),
(3, 'Books');

INSERT INTO suppliers VALUES
(101, 'ABC Traders'),
(102, 'XYZ Suppliers'),
(103, 'Global Stores');

INSERT INTO employees VALUES
(1, 'Ravi', NULL),
(2, 'Meena', 1),
(3, 'Kumar', 1),
(4, 'Anu', 2);

INSERT INTO products VALUES
(1, 'Laptop', 1, 101),
(2, 'Mobile', 1, 102),
(3, 'Shirt', 2, 103),
(4, 'Novel', 3, 101),
(5, 'Headphones', 1, NULL);

INSERT INTO orders VALUES
(101, 1, 5000),
(102, 1, 3000),
(103, 2, 7000),
(104, 3, 2000);

INSERT INTO order_items VALUES
(101, 1, 1, 4000),
(101, 2, 1, 1000),
(102, 3, 2, 1500),
(103, 4, 2, 3500),
(104, 2, 2, 1000);

-- =====================================================
-- 4. REPORTING QUERIES
-- =====================================================

-- Q1. Find customers who have never placed an order.
-- Concept: LEFT JOIN + IS NULL

SELECT c.customer_id, c.customer_name
FROM customers c
LEFT JOIN orders o
    ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;


-- Q2. Calculate total revenue per category.
-- Concept: JOIN + GROUP BY + SUM

SELECT c.category_name,
       SUM(oi.quantity * oi.unit_price) AS total_revenue
FROM categories c
JOIN products p
    ON c.category_id = p.category_id
JOIN order_items oi
    ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name
ORDER BY total_revenue DESC, c.category_name;


-- Q3. Find categories whose average revenue per order
-- is greater than 3000.
-- Concept: CTE + GROUP BY + HAVING

WITH category_order_revenue AS (
    SELECT p.category_id,
           oi.order_id,
           SUM(oi.quantity * oi.unit_price) AS order_revenue
    FROM products p
    JOIN order_items oi
        ON p.product_id = oi.product_id
    GROUP BY p.category_id, oi.order_id
)
SELECT c.category_name,
       AVG(cor.order_revenue) AS average_order_revenue
FROM categories c
JOIN category_order_revenue cor
    ON c.category_id = cor.category_id
GROUP BY c.category_id, c.category_name
HAVING AVG(cor.order_revenue) > 3000;


-- Q4. Display employees along with their managers.
-- Concept: SELF JOIN

SELECT e.employee_name AS employee,
       m.employee_name AS manager
FROM employees e
LEFT JOIN employees m
    ON e.manager_id = m.employee_id;


-- Q5. Display all products and suppliers using UNION.
-- Concept: UNION

SELECT 'Product' AS type, product_name AS name
FROM products

UNION

SELECT 'Supplier' AS type, supplier_name AS name
FROM suppliers

ORDER BY type, name;


-- Q6. Find customers who placed more than one order.
-- Concept: GROUP BY + HAVING + COUNT

SELECT c.customer_name,
       COUNT(o.order_id) AS total_orders
FROM customers c
JOIN orders o
    ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING COUNT(o.order_id) > 1;


-- Q7. Find the highest-value order for each customer.
-- Concept: Correlated Subquery + MAX

SELECT o.customer_id,
       o.order_id,
       o.total_amount
FROM orders o
WHERE o.total_amount = (
    SELECT MAX(o2.total_amount)
    FROM orders o2
    WHERE o2.customer_id = o.customer_id
);


-- Q8. Find products that do not have a supplier.
-- Concept: LEFT JOIN + IS NULL

SELECT p.product_id, p.product_name
FROM products p
LEFT JOIN suppliers s
    ON p.supplier_id = s.supplier_id
WHERE s.supplier_id IS NULL;


-- Q9. Calculate total revenue per customer.
-- Concept: JOIN + GROUP BY + SUM

SELECT c.customer_name,
       SUM(o.total_amount) AS total_revenue
FROM customers c
JOIN orders o
    ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
ORDER BY total_revenue DESC;


-- Q10. Classify orders based on their amount.
-- Concept: CASE

SELECT order_id,
       total_amount,
       CASE
           WHEN total_amount >= 5000 THEN 'High'
           WHEN total_amount >= 2500 THEN 'Medium'
           ELSE 'Low'
       END AS order_category
FROM orders;

-- =====================================================
-- END OF DAY 20
-- =====================================================
