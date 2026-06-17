import java.util.UUID;

// Payment Service class
public class PaymentService {

    public enum PaymentStatus {
        SUCCESS,
        FAILED
    }

    // Simulate payment processing
    public PaymentStatus processPayment(String orderId, double amount) {
        System.out.println("\nProcessing payment for Order: " + orderId);
        System.out.println("Amount: ₹" + amount);

        // Simulate random success/failure
        boolean isSuccess = Math.random() > 0.2;

        if (isSuccess) {
            String transactionId = UUID.randomUUID().toString();
            System.out.println("Payment Successful!");
            System.out.println("Transaction ID: " + transactionId);
            return PaymentStatus.SUCCESS;
        } else {
            System.out.println("Payment Failed!");
            return PaymentStatus.FAILED;
        }
    }
}