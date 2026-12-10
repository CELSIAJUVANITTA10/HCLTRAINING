USE bank_transfer_lab;

-- Run once before the locking experiment to reset account 103.
UPDATE accounts
SET balance = 8000
WHERE account_id = 103;

SELECT * FROM accounts WHERE account_id = 103;

-- Then use TWO separate MySQL sessions.
--
-- SESSION A:
-- START TRANSACTION;
-- SELECT balance FROM accounts
-- WHERE account_id = 103
-- FOR UPDATE;
--
-- SESSION B (this SELECT waits while Session A holds the lock):
-- START TRANSACTION;
-- SELECT balance FROM accounts
-- WHERE account_id = 103
-- FOR UPDATE;
--
-- SESSION A:
-- UPDATE accounts
-- SET balance = balance - 1000
-- WHERE account_id = 103;
-- COMMIT;
--
-- SESSION B: its waiting SELECT completes and sees 7000.
-- Then run:
-- UPDATE accounts
-- SET balance = balance - 2000
-- WHERE account_id = 103;
-- COMMIT;
--
-- Final verification:
-- SELECT * FROM accounts WHERE account_id = 103;
-- Expected balance: 5000.
