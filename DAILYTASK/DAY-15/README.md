# DAY-15: Price Aggregator using Java Concurrency

## Objective
Develop a Price Aggregator that fetches product prices from multiple suppliers using Java Multithreading, ExecutorService, Callable, and CompletableFuture.

## Concepts Covered

- **Multithreading:** Execute multiple supplier tasks concurrently.
- **Thread.sleep():** Simulate supplier response delays.
- **ExecutorService:** Manage a pool of worker threads.
- **Callable:** Execute tasks that return results.
- **Future:** Retrieve results from asynchronous tasks.
- **invokeAll():** Execute multiple Callable tasks and collect their results.
- **CompletableFuture:** Perform asynchronous computations.
- **allOf():** Wait for multiple asynchronous tasks to complete.
- **exceptionally():** Handle asynchronous failures and provide fallback values.
- **Performance Measurement:** Compare sequential and concurrent execution times.

## Program Features

1. Fetches prices from three different suppliers.
2. Compares sequential execution with concurrent execution.
3. Uses ExecutorService and Callable to execute supplier tasks.
4. Collects results using Future.
5. Uses CompletableFuture for asynchronous price fetching.
6. Handles supplier failures using exceptionally().
7. Provides a fallback price when a supplier fails.
8. Measures execution time for different approaches.

## Expected Output
See `output.txt` for the program output.

## Learning Outcome
Understood Java multithreading, ExecutorService, Callable, Future, CompletableFuture, asynchronous execution, exception handling, and concurrency performance improvements.
