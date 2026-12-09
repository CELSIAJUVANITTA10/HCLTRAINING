
-- =====================================================
-- HCL DAY 21: MYSQL CONSTRAINTS, INDEXES, VIEWS
-- AND CASCADING DELETES
-- Database: ecommerce_day21
-- =====================================================

-- DATABASE SETUP
CREATE DATABASE IF NOT EXISTS ecommerce_day21;
USE ecommerce_day21;

-- =====================================================
-- SECTION 1: CREATE TABLES
-- =====================================================

CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(50) NOT NULL,
    email VARCHAR(100)
);

CREATE TABLE categories (
    category_id INT PRIMARY KEY,
    category_name VARCHAR(50) NOT NULL
);

CREATE TABLE suppliers (
    supplier_id INT PRIMARY KEY,
    supplier_name VARCHAR(50) NOT NULL
);

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(50) NOT NULL,
    category_id INT,
    supplier_id INT,
    CONSTRAINT fk_products_category
        FOREIGN KEY (category_id)
        REFERENCES categories(category_id),
    CONSTRAINT fk_products_supplier
        FOREIGN KEY (supplier_id)
        REFERENCES suppliers(supplier_id)
);

CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    order_date DATE,
    total_amount DECIMAL(10,2),
    CONSTRAINT fk_orders_customer
        FOREIGN KEY (customer_id)
        REFERENCES customers(customer_id)
        ON DELETE RESTRICT
);

CREATE TABLE order_items (
    order_id INT,
    product_id INT,
    quantity INT,
    unit_price DECIMAL(10,2),
    PRIMARY KEY (order_id, product_id),
    CONSTRAINT fk_items_order
        FOREIGN KEY (order_id)
        REFERENCES orders(order_id)
        ON DELETE RESTRICT,
    CONSTRAINT fk_items_product
        FOREIGN KEY (product_id)
        REFERENCES products(product_id)
);

-- =====================================================
-- SECTION 2: INSERT SAMPLE DATA
-- =====================================================

INSERT INTO customers VALUES
(1, 'Arun', 'arun@gmail.com'),
(2, 'Priya', 'priya@gmail.com'),
(3, 'Karthik', 'karthik@gmail.com'),
(4, 'Divya', 'divya@gmail.com');

INSERT INTO categories VALUES
(1, 'Electronics'),
(2, 'Clothing'),
(3, 'Books');

INSERT INTO suppliers VALUES
(101, 'ABC Traders'),
(102, 'XYZ Suppliers'),
(103, 'Global Stores');

INSERT INTO products VALUES
(1, 'Laptop', 1, 101),
(2, 'Mobile', 1, 102),
(3, 'Shirt', 2, 103),
(4, 'Novel', 3, 101),
(5, 'Headphones', 1, 101);

INSERT INTO orders VALUES
(1001, 1, '2026-12-01', 55000),
(1002, 2, '2026-12-02', 25000),
(1003, 1, '2026-12-03', 3000),
(1004, 3, '2026-12-04', 1500);

INSERT INTO order_items VALUES
(1001, 1, 1, 50000),
(1001, 5, 1, 5000),
(1002, 2, 1, 25000),
(1003, 3, 2, 1500),
(1004, 4, 1, 1500);

-- Verify initial data
SHOW TABLES;
SELECT * FROM customers;
SELECT * FROM products;
SELECT * FROM orders;
SELECT * FROM order_items;

-- =====================================================
-- TASK 1: ADD CONSTRAINTS
-- =====================================================

-- Unique constraint: prevent duplicate customer emails
ALTER TABLE customers
ADD CONSTRAINT uq_customer_email UNIQUE (email);

-- Check constraint: order amount cannot be negative
ALTER TABLE orders
ADD CONSTRAINT chk_order_amount CHECK (total_amount >= 0);

-- Check constraint: quantity must be greater than zero
ALTER TABLE order_items
ADD CONSTRAINT chk_item_quantity CHECK (quantity > 0);

-- Check constraint: unit price cannot be negative
ALTER TABLE order_items
ADD CONSTRAINT chk_item_price CHECK (unit_price >= 0);

-- Verify constraints
SHOW CREATE TABLE customers;
SHOW CREATE TABLE orders;
SHOW CREATE TABLE order_items;

-- -----------------------------------------------------
-- INVALID TESTS: Execute EACH statement separately.
-- Each should fail with a constraint error.
-- -----------------------------------------------------

-- Test 1: Duplicate email (UNIQUE violation)
-- INSERT INTO customers VALUES
-- (5, 'Test User', 'arun@gmail.com');

-- Test 2: Negative order amount (CHECK violation)
-- INSERT INTO orders VALUES
-- (1005, 4, '2026-12-05', -500);

-- Test 3: Zero quantity (CHECK violation)
-- INSERT INTO order_items VALUES
-- (1001, 2, 0, 1000);

-- Test 4: Negative unit price (CHECK violation)
-- INSERT INTO order_items VALUES
-- (1001, 2, 1, -100);

-- Test 5: Invalid UPDATE (CHECK violation)
-- UPDATE orders
-- SET total_amount = -100
-- WHERE order_id = 1001;

-- =====================================================
-- TASK 2: COMPOSITE INDEX
-- =====================================================

-- Query plan BEFORE creating index
EXPLAIN
SELECT customer_id, order_date
FROM orders
WHERE customer_id = 1
ORDER BY order_date;

-- Create composite index
CREATE INDEX idx_orders_customer_date
ON orders(customer_id, order_date);

-- Query plan AFTER creating index
EXPLAIN
SELECT customer_id, order_date
FROM orders
WHERE customer_id = 1
ORDER BY order_date;

-- Inspect indexes
SHOW INDEX FROM orders;

-- =====================================================
-- TASK 3: REPORTING VIEW
-- Category-wise revenue report
-- =====================================================

CREATE VIEW category_revenue_report AS
SELECT
    c.category_id,
    c.category_name,
    COALESCE(SUM(oi.quantity * oi.unit_price), 0) AS total_revenue
FROM categories c
LEFT JOIN products p
    ON c.category_id = p.category_id
LEFT JOIN order_items oi
    ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name;

-- Display report
SELECT * FROM category_revenue_report;

-- =====================================================
-- TASK 4: CASCADING DELETES
-- =====================================================

-- Modify customer-to-order relationship
ALTER TABLE orders
DROP FOREIGN KEY fk_orders_customer;

ALTER TABLE orders
ADD CONSTRAINT fk_orders_customer
FOREIGN KEY (customer_id)
REFERENCES customers(customer_id)
ON DELETE CASCADE;

-- Modify order-to-order_items relationship
ALTER TABLE order_items
DROP FOREIGN KEY fk_items_order;

ALTER TABLE order_items
ADD CONSTRAINT fk_items_order
FOREIGN KEY (order_id)
REFERENCES orders(order_id)
ON DELETE CASCADE;

-- Create dedicated test customer and order
INSERT INTO customers VALUES
(99, 'Cascade Test', 'cascade@gmail.com');

INSERT INTO orders VALUES
(9999, 99, '2026-12-09', 2000);

INSERT INTO order_items VALUES
(9999, 1, 2, 1000);

-- Verify test records exist
SELECT * FROM customers WHERE customer_id = 99;
SELECT * FROM orders WHERE order_id = 9999;
SELECT * FROM order_items WHERE order_id = 9999;

-- Delete parent customer
DELETE FROM customers
WHERE customer_id = 99;

-- Verify cascading deletion
-- Customer, order and order items should all be deleted.
SELECT * FROM customers WHERE customer_id = 99;
SELECT * FROM orders WHERE order_id = 9999;
SELECT * FROM order_items WHERE order_id = 9999;

-- =====================================================
-- FINAL VERIFICATION
-- =====================================================

SHOW TABLES;
SHOW INDEX FROM orders;
SELECT * FROM category_revenue_report;

-- END OF DAY 21
