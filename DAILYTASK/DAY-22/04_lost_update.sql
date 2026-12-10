USE bank_transfer_lab;

-- Run once before the two-session experiment.
-- Ensure account 103 starts at 8000.
UPDATE accounts
SET balance = 8000
WHERE account_id = 103;

SELECT * FROM accounts WHERE account_id = 103;

-- LOST UPDATE DEMONSTRATION (use two separate MySQL sessions)
--
-- Session A:
-- START TRANSACTION;
-- SELECT balance FROM accounts WHERE account_id = 103;
--
-- Session B:
-- START TRANSACTION;
-- SELECT balance FROM accounts WHERE account_id = 103;
--
-- Session B:
-- UPDATE accounts SET balance = 6000 WHERE account_id = 103;
-- COMMIT;
--
-- Session A (using its stale calculation: 8000 - 1000):
-- UPDATE accounts SET balance = 7000 WHERE account_id = 103;
-- COMMIT;
--
-- Verify:
-- SELECT balance FROM accounts WHERE account_id = 103;
-- Actual balance is 7000, but the correct balance should be 5000.
