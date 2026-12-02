
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class SubscriptionCalculator {

    // Custom exception
    static class SubscriptionNotFoundException
            extends RuntimeException {

        public SubscriptionNotFoundException(String message) {
            super(message);
        }
    }


    // Subscription model
    static class Subscription {

        private int id;
        private String customerName;
        private LocalDate startDate;
        private int durationMonths;
        private int gracePeriodDays;

        public Subscription(int id, String customerName,
                            LocalDate startDate,
                            int durationMonths,
                            int gracePeriodDays) {

            this.id = id;
            this.customerName = customerName;
            this.startDate = startDate;
            this.durationMonths = durationMonths;
            this.gracePeriodDays = gracePeriodDays;
        }

        public int getId() {
            return id;
        }

        public String getCustomerName() {
            return customerName;
        }

        public LocalDate getStartDate() {
            return startDate;
        }

        public int getDurationMonths() {
            return durationMonths;
        }

        public int getGracePeriodDays() {
            return gracePeriodDays;
        }

        public LocalDate getExpiryDate() {
            return startDate.plusMonths(durationMonths);
        }

        public LocalDate getGraceExpiryDate() {
            return getExpiryDate().plusDays(gracePeriodDays);
        }
    }


    // Subscription service
    static class SubscriptionService {

        private Map<Integer, Subscription> subscriptions =
                new HashMap<>();

        public void addSubscription(Subscription subscription) {

            if (subscription == null) {
                throw new IllegalArgumentException(
                        "Subscription cannot be null"
                );
            }

            if (subscription.getId() <= 0) {
                throw new IllegalArgumentException(
                        "Invalid subscription ID"
                );
            }

            if (subscription.getDurationMonths() <= 0) {
                throw new IllegalArgumentException(
                        "Duration must be positive"
                );
            }

            if (subscription.getGracePeriodDays() < 0) {
                throw new IllegalArgumentException(
                        "Grace period cannot be negative"
                );
            }

            if (subscriptions.containsKey(subscription.getId())) {
                throw new IllegalArgumentException(
                        "Duplicate subscription ID"
                );
            }

            subscriptions.put(subscription.getId(), subscription);
        }


        // Optional-based lookup instead of returning null
        public Optional<Subscription> findSubscription(int id) {
            return Optional.ofNullable(subscriptions.get(id));
        }


        // orElseThrow with custom exception
        public Subscription getSubscription(int id) {

            return findSubscription(id)
                    .orElseThrow(() ->
                            new SubscriptionNotFoundException(
                                    "Subscription not found: " + id
                            )
                    );
        }
    }


    public static void main(String[] args) {

        SubscriptionService service = new SubscriptionService();

        // 1. Add sample subscriptions
        Subscription s1 = new Subscription(
                101,
                "Priya",
                LocalDate.of(2026, 11, 1),
                3,
                7
        );

        Subscription s2 = new Subscription(
                102,
                "Arun",
                LocalDate.of(2026, 10, 15),
                1,
                5
        );

        service.addSubscription(s1);
        service.addSubscription(s2);


        // 2. Expiry date calculation
        System.out.println("1. SUBSCRIPTION EXPIRY");

        Subscription subscription = service.getSubscription(101);

        System.out.println("Customer: "
                + subscription.getCustomerName());

        System.out.println("Start Date: "
                + subscription.getStartDate());

        System.out.println("Expiry Date: "
                + subscription.getExpiryDate());

        System.out.println("Grace Expiry Date: "
                + subscription.getGraceExpiryDate());


        // 3. Days remaining
        System.out.println("\n2. DAYS REMAINING");

        LocalDate today = LocalDate.now();

        long daysRemaining = ChronoUnit.DAYS.between(
                today,
                subscription.getExpiryDate()
        );

        System.out.println("Today: " + today);

        if (daysRemaining > 0) {
            System.out.println("Days remaining: " + daysRemaining);
        } else if (daysRemaining == 0) {
            System.out.println("Subscription expires today!");
        } else {
            System.out.println("Subscription has expired!");
        }


        // 4. Grace period calculation
        System.out.println("\n3. GRACE PERIOD");

        long graceDaysRemaining = ChronoUnit.DAYS.between(
                today,
                subscription.getGraceExpiryDate()
        );

        System.out.println("Grace period: "
                + subscription.getGracePeriodDays() + " days");

        System.out.println("Days until grace expiry: "
                + graceDaysRemaining);


        // 5. IST and UTC conversion
        System.out.println("\n4. IST AND UTC CONVERSION");

        ZoneId ist = ZoneId.of("Asia/Kolkata");
        ZoneId utc = ZoneId.of("UTC");

        ZonedDateTime istTime =
                ZonedDateTime.now(ist);

        ZonedDateTime utcTime =
                istTime.withZoneSameInstant(utc);

        System.out.println("IST Time: " + istTime);
        System.out.println("UTC Time: " + utcTime);

        ZonedDateTime convertedBack =
                utcTime.withZoneSameInstant(ist);

        System.out.println("Converted back to IST: "
                + convertedBack);


        // 6. Optional lookup
        System.out.println("\n5. OPTIONAL LOOKUP");

        Optional<Subscription> result =
                service.findSubscription(102);

        result.ifPresentOrElse(
                sub -> System.out.println(
                        "Found: " + sub.getCustomerName()
                ),
                () -> System.out.println("Subscription not found")
        );


        // 7. Custom exception using orElseThrow
        System.out.println("\n6. CUSTOM EXCEPTION");

        try {
            service.getSubscription(999);
        } catch (SubscriptionNotFoundException e) {
            System.out.println(e.getMessage());
        }


        System.out.println("\nSUBSCRIPTION CALCULATOR COMPLETED!");
    }
}
