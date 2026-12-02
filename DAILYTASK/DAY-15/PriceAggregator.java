
import java.util.*;
import java.util.concurrent.*;

public class PriceAggregator {

    // Simulated supplier
    static class PriceSupplier {

        static double fetchPrice(String supplier, double price,
                                 int delay, boolean shouldFail)
                throws InterruptedException {

            System.out.println(
                supplier + " is fetching price..."
            );

            Thread.sleep(delay);

            if (shouldFail) {
                throw new RuntimeException(
                    supplier + " is unavailable!"
                );
            }

            System.out.println(
                supplier + " returned: Rs." + price
            );

            return price;
        }
    }

    // Callable task for ExecutorService
    static class SupplierTask implements Callable<Double> {

        private final String supplier;
        private final double price;
        private final int delay;

        SupplierTask(String supplier, double price, int delay) {
            this.supplier = supplier;
            this.price = price;
            this.delay = delay;
        }

        @Override
        public Double call() throws Exception {
            return PriceSupplier.fetchPrice(
                supplier, price, delay, false
            );
        }
    }

    // 1. Sequential execution
    static void sequentialFetch() throws InterruptedException {

        System.out.println("\n--- SEQUENTIAL EXECUTION ---");

        long start = System.nanoTime();

        double p1 = PriceSupplier.fetchPrice(
            "Supplier A", 1000, 1000, false
        );

        double p2 = PriceSupplier.fetchPrice(
            "Supplier B", 950, 1500, false
        );

        double p3 = PriceSupplier.fetchPrice(
            "Supplier C", 1100, 2000, false
        );

        System.out.println("Prices: " + p1 + ", " + p2 + ", " + p3);

        long end = System.nanoTime();

        System.out.printf(
            "Sequential time: %.2f seconds%n",
            (end - start) / 1_000_000_000.0
        );
    }

    // 2. ExecutorService + Callable
    static void executorFetch() throws Exception {

        System.out.println("\n--- EXECUTOR SERVICE + CALLABLE ---");

        long start = System.nanoTime();

        ExecutorService executor =
            Executors.newFixedThreadPool(3);

        try {
            List<Callable<Double>> tasks = Arrays.asList(
                new SupplierTask("Supplier A", 1000, 1000),
                new SupplierTask("Supplier B", 950, 1500),
                new SupplierTask("Supplier C", 1100, 2000)
            );

            List<Future<Double>> futures =
                executor.invokeAll(tasks);

            List<Double> prices = new ArrayList<>();

            for (Future<Double> future : futures) {
                prices.add(future.get());
            }

            System.out.println("Prices: " + prices);

        } finally {
            executor.shutdown();
        }

        long end = System.nanoTime();

        System.out.printf(
            "ExecutorService time: %.2f seconds%n",
            (end - start) / 1_000_000_000.0
        );
    }

    // 3. CompletableFuture
    static void completableFutureFetch() {

        System.out.println("\n--- COMPLETABLE FUTURE ---");

        long start = System.nanoTime();

        CompletableFuture<Double> f1 =
            CompletableFuture.supplyAsync(() -> {
                try {
                    return PriceSupplier.fetchPrice(
                        "Supplier A", 1000, 1000, false
                    );
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new CompletionException(e);
                }
            });

        CompletableFuture<Double> f2 =
            CompletableFuture.supplyAsync(() -> {
                try {
                    return PriceSupplier.fetchPrice(
                        "Supplier B", 950, 1500, false
                    );
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new CompletionException(e);
                }
            });

        CompletableFuture<Double> f3 =
            CompletableFuture.supplyAsync(() -> {
                try {
                    return PriceSupplier.fetchPrice(
                        "Supplier C", 1100, 2000, true
                    );
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new CompletionException(e);
                }
            }).exceptionally(ex -> {
                System.out.println(
                    "Supplier C failed: " + ex.getMessage()
                );

                System.out.println(
                    "Using fallback price: Rs.1050"
                );

                return 1050.0;
            });

        CompletableFuture<Void> allTasks =
            CompletableFuture.allOf(f1, f2, f3);

        allTasks.join();

        System.out.println(
            "Prices: " + f1.join() + ", "
            + f2.join() + ", " + f3.join()
        );

        long end = System.nanoTime();

        System.out.printf(
            "CompletableFuture time: %.2f seconds%n",
            (end - start) / 1_000_000_000.0
        );
    }

    public static void main(String[] args) throws Exception {

        sequentialFetch();

        executorFetch();

        completableFutureFetch();
    }
}
