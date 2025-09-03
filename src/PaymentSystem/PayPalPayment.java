
package PaymentSystem;

/**
 *
 * @author Yolanda Mackenzie
 */
// Subclass for PayPal Payment
class PayPalPayment extends Payment {
    private double amount;

    @Override
    public void processPayment(double amount) {
        this.amount = amount;
        logInToPayPal();
        System.out.println("Processing PayPal payment of R" + amount);
    }

    @Override
    public String generateReceipt() {
        return "PayPal Payment Receipt for R" + amount;
    }

    // Additional method
    public void logInToPayPal() {
        System.out.println("Logging into PayPal account...");
    }
}