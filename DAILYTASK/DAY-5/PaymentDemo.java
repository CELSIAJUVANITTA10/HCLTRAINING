
import java.util.Objects;

// 1. Abstract Payment class
abstract class Payment {

    private String transactionId;
    private String payerName;

    public Payment(String transactionId, String payerName) {

        if (transactionId == null || transactionId.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid transaction ID");
        }

        if (payerName == null || payerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid payer name");
        }

        this.transactionId = transactionId;
        this.payerName = payerName;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getPayerName() {
        return payerName;
    }

    // Abstract method
    public abstract void processPayment(double amount);
}

// 2. Refundable interface
interface Refundable {

    void refund(double amount);
}

// 3. Card Payment class
class CardPayment extends Payment implements Refundable {

    private String cardNumber;

    public CardPayment(String transactionId, String payerName,
                       String cardNumber) {

        super(transactionId, payerName);

        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            throw new IllegalArgumentException("Invalid card number");
        }

        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment(double amount) {

        System.out.println("Processing Card Payment...");
        System.out.println("Card ending: "
                + cardNumber.substring(12));
        System.out.println("Amount paid: Rs. " + amount);
        System.out.println("Card payment successful!");
    }

    @Override
    public void refund(double amount) {

        System.out.println("Card refund processed: Rs. " + amount);
    }
}

// 4. UPI Payment class
class UPIPayment extends Payment implements Refundable {

    private String upiId;

    public UPIPayment(String transactionId, String payerName,
                      String upiId) {

        super(transactionId, payerName);

        if (upiId == null ||
            !upiId.matches("[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+")) {

            throw new IllegalArgumentException("Invalid UPI ID");
        }

        this.upiId = upiId;
    }

    @Override
    public void processPayment(double amount) {

        System.out.println("Processing UPI Payment...");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount paid: Rs. " + amount);
        System.out.println("UPI payment successful!");
    }

    @Override
    public void refund(double amount) {

        System.out.println("UPI refund processed: Rs. " + amount);
    }
}

// 5. Cash Payment class
class CashPayment extends Payment {

    public CashPayment(String transactionId, String payerName) {
        super(transactionId, payerName);
    }

    @Override
    public void processPayment(double amount) {

        System.out.println("Processing Cash Payment...");
        System.out.println("Amount paid: Rs. " + amount);
        System.out.println("Cash payment successful!");
    }
}

// 6. Payment service with overloaded pay() methods
class PaymentService {

    // First overloaded method
    public void pay(Payment payment, double amount) {

        validateAmount(amount);

        System.out.println("\nTransaction ID: "
                + payment.getTransactionId());

        System.out.println("Payer: " + payment.getPayerName());

        payment.processPayment(amount);
    }

    // Second overloaded method
    public void pay(Payment payment, double amount,
                    String reference) {

        validateAmount(amount);

        if (reference == null || reference.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid reference");
        }

        System.out.println("\nPayment Reference: " + reference);

        pay(payment, amount);
    }

    private void validateAmount(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Payment amount must be positive and finite");
        }
    }
}

// 7. Main class
public class PaymentDemo {

    public static void main(String[] args) {

        PaymentService service = new PaymentService();

        // Creating different payment objects
        Payment card = new CardPayment(
                "TXN101",
                "Arun",
                "1234567812345678"
        );

        Payment upi = new UPIPayment(
                "TXN102",
                "Priya",
                "priya@oksbi"
        );

        Payment cash = new CashPayment(
                "TXN103",
                "Rahul"
        );

        // First overloaded pay() method
        System.out.println("===== CARD PAYMENT =====");
        service.pay(card, 2000);

        // Second overloaded pay() method
        System.out.println("\n===== UPI PAYMENT =====");
        service.pay(upi, 1500, "ORDER-UPI-101");

        // Cash payment
        System.out.println("\n===== CASH PAYMENT =====");
        service.pay(cash, 500);

        // Refund demonstration
        System.out.println("\n===== REFUND =====");

        if (card instanceof Refundable) {
            ((Refundable) card).refund(500);
        }

        if (upi instanceof Refundable) {
            ((Refundable) upi).refund(300);
        }

        System.out.println("\n===== ALL PAYMENTS COMPLETED =====");
    }
}
