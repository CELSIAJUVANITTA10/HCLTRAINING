USE bank_transfer_lab;

-- Expected starting balances after the successful transfer:
-- Arun = 8000, Bala = 7000, Charan = 8000

SELECT * FROM accounts;

START TRANSACTION;

UPDATE accounts
SET balance = balance - 1000
WHERE account_id = 101
  AND balance >= 1000;

UPDATE accounts
SET balance = balance + 1000
WHERE account_id = 102;

-- Intentionally cause a duplicate-primary-key error.
-- Execute this statement separately, then execute ROLLBACK separately.
INSERT INTO accounts (account_id, account_holder, balance)
VALUES (101, 'Duplicate Account', 5000);

-- After the INSERT error, run this manually in the SAME session:
ROLLBACK;

-- Verify that balances are unchanged from before this failed transfer.
SELECT * FROM accounts;
