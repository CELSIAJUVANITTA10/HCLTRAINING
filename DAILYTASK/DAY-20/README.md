
# Day 20 - E-Commerce SQL Reporting

## Objective

To perform real-world reporting operations on an E-Commerce database using MySQL 8.0.

This task focuses on retrieving meaningful business information using SQL joins, aggregate functions, subqueries, CTEs, and set operations.

## Database

- Database Name: `ecommerce_day20`
- DBMS: MySQL 8.0

## Tables Created

1. Customers
2. Categories
3. Suppliers
4. Employees
5. Products
6. Orders
7. Order_Items

## Reporting Questions and Concepts

| No. | Reporting Task | SQL Concepts |
|---|---|---|
| 1 | Find customers who never placed an order | LEFT JOIN, IS NULL |
| 2 | Calculate revenue per category | JOIN, GROUP BY, SUM |
| 3 | Find categories with average order revenue above 3000 | CTE, HAVING, AVG |
| 4 | Display employees and their managers | SELF JOIN |
| 5 | Display products and suppliers | UNION |
| 6 | Find customers with more than one order | GROUP BY, HAVING, COUNT |
| 7 | Find the highest-value order per customer | Correlated Subquery, MAX |
| 8 | Find products without suppliers | LEFT JOIN, IS NULL |
| 9 | Calculate total revenue per customer | JOIN, GROUP BY, SUM |
| 10 | Classify orders based on amount | CASE |

## Key Learnings

- Understood INNER JOIN and LEFT JOIN.
- Learned how to identify unmatched records using IS NULL.
- Practised aggregate functions such as SUM(), AVG(), and COUNT().
- Used GROUP BY and HAVING for grouped reporting.
- Implemented SELF JOIN to retrieve employee-manager relationships.
- Used UNION to combine results from different tables.
- Practised correlated subqueries.
- Used Common Table Expressions (CTEs).
- Implemented conditional logic using CASE.

## How to Execute

1. Open MySQL Workbench.
2. Open `day20.sql`.
3. Execute the SQL script.
4. Verify the table creation and sample data.
5. Execute and verify all 10 reporting queries.

## Conclusion

Successfully implemented 10 E-Commerce reporting queries using MySQL.

This task improved practical understanding of SQL joins, grouping, filtering, subqueries, CTEs, and set operations.
