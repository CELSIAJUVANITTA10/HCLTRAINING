USE bank_transfer_lab;

SELECT * FROM accounts;

START TRANSACTION;

UPDATE accounts
SET balance = balance - 2000
WHERE account_id = 101
  AND balance >= 2000;

UPDATE accounts
SET balance = balance + 2000
WHERE account_id = 102;

SELECT * FROM accounts;

COMMIT;

SELECT * FROM accounts;
SELECT SUM(balance) AS total_balance FROM accounts;
