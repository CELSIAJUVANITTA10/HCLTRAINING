CREATE DATABASE IF NOT EXISTS bank_transfer_lab;
USE bank_transfer_lab;

DROP TABLE IF EXISTS accounts;

CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(100) NOT NULL,
    balance DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    CHECK (balance >= 0)
) ENGINE = InnoDB;

INSERT INTO accounts (account_id, account_holder, balance)
VALUES
(101, 'Arun', 10000.00),
(102, 'Bala', 5000.00),
(103, 'Charan', 8000.00);

SELECT * FROM accounts;
SELECT SUM(balance) AS total_balance FROM accounts;
