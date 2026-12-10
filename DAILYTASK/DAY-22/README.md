# DAY 22 – Bank Transfer Lab: Transactions & Concurrency

## Objective
Understand MySQL transactions, COMMIT, ROLLBACK, lost updates, and row-level locking through a practical bank-transfer simulation.

## Technologies
- MySQL 8
- InnoDB storage engine
- MySQL Workbench or MySQL command line

## Tasks
1. Create the `bank_transfer_lab` database and `accounts` table.
2. Transfer ₹2,000 from Arun to Bala and commit the transaction.
3. Force a duplicate-primary-key error during another transfer, then roll back the transaction.
4. Reproduce a lost update using two independent MySQL sessions.
5. Prevent the lost update using `SELECT ... FOR UPDATE`.

## SQL files

| File | Purpose |
|---|---|
| `01_create_database.sql` | Create database, table, and sample accounts |
| `02_commit_transfer.sql` | Successful bank transfer using COMMIT |
| `03_rollback_transfer.sql` | Forced failure followed by ROLLBACK |
| `04_lost_update.sql` | Two-session lost-update experiment |
| `05_select_for_update.sql` | Two-session row-locking solution |

## Important execution notes
- Use InnoDB because it supports transactions and row-level locking.
- Run the SQL files in order.
- Run `03_rollback_transfer.sql` in one session. The duplicate-key INSERT intentionally fails. In that same session, execute `ROLLBACK;` manually after the error.
- The lost-update and `SELECT ... FOR UPDATE` demonstrations require two separate connections/sessions. Follow the step-by-step SQL comments in the respective files.
- For the two-session experiments, complete each step in the specified order. Do not run the entire file as one batch.

## Expected results
- Initial total balance: ₹23,000.
- After the successful ₹2,000 transfer: Arun ₹8,000; Bala ₹7,000; Charan ₹8,000.
- After the failed transfer and rollback: balances remain unchanged.
- Lost-update experiment: actual balance becomes ₹7,000 instead of the correct ₹5,000.
- With `SELECT ... FOR UPDATE`: final balance becomes ₹5,000.

## Concepts learned
- ACID properties
- `START TRANSACTION`
- `COMMIT` and `ROLLBACK`
- Concurrent transactions
- Lost Update problem
- Pessimistic locking
- `SELECT ... FOR UPDATE`
- InnoDB row-level locking

## Evidence
Save execution screenshots in the `evidence/` folder.
