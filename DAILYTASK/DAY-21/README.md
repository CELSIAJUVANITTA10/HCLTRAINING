
# HCL Training - Day 21

## Topic
MySQL Constraints, Composite Indexes, Reporting Views and Cascading Deletes.

## Database
`ecommerce_day21`

## Tables Created
1. customers
2. categories
3. suppliers
4. products
5. orders
6. order_items

---

## 1. Constraints

Added the following constraints to the existing tables:

- **UNIQUE:** Prevents duplicate customer email addresses.
- **CHECK:** Ensures order total amount is not negative.
- **CHECK:** Ensures order item quantity is greater than zero.
- **CHECK:** Ensures product unit price is not negative.

### Invalid Data Testing

Tested invalid INSERT and UPDATE operations to verify that MySQL rejects:

1. Duplicate customer email.
2. Negative order amount.
3. Zero order quantity.
4. Negative unit price.
5. Updating an order with a negative amount.

**Result:** MySQL rejects invalid data that violates the defined constraints.

---

## 2. Composite Index

Created a composite index on the `orders` table.

**Index Name:** `idx_orders_customer_date`

**Columns:**
- `customer_id`
- `order_date`

### Testing

- Executed EXPLAIN before creating the index.
- Created the composite index.
- Executed EXPLAIN again after creating the index.
- Compared both query execution plans.

**Result:** Observed how a composite index can help MySQL optimize queries that filter by customer ID and sort by order date.

Note: MySQL may choose a table scan for a small dataset even when an index exists.

---

## 3. Reporting View

Created a SQL view named:

`category_revenue_report`

### Purpose

Generates a category-wise revenue report using the following tables:

- categories
- products
- order_items

Revenue is calculated using:

`quantity * unit_price`

Used LEFT JOIN and GROUP BY to display revenue for each category, including categories without sales.

**Result:** Successfully created and queried the reporting view.

---

## 4. Cascading Deletes

Implemented cascading deletes using:

`ON DELETE CASCADE`

### Relationships

- customers → orders
- orders → order_items

### Testing

1. Inserted a dedicated test customer.
2. Inserted an order for that customer.
3. Inserted an order item for that order.
4. Deleted the parent customer.
5. Verified the related order and order item were automatically deleted.

**Result:** Child records were automatically deleted when the parent customer was deleted.

---

## SQL Concepts Practiced

- PRIMARY KEY
- FOREIGN KEY
- UNIQUE
- CHECK
- ALTER TABLE
- CREATE INDEX
- Composite Index
- EXPLAIN
- CREATE VIEW
- JOIN
- GROUP BY
- ON DELETE CASCADE

---

## Files Included

| File | Description |
|---|---|
| `day21.sql` | Database creation and SQL implementation |
| `README.md` | Task documentation |
| `output.txt` | Execution results and test evidence |

---

## Conclusion

Successfully practiced MySQL constraints, invalid data validation, composite indexing, query execution plan analysis, reporting views and cascading deletes using an e-commerce database.
