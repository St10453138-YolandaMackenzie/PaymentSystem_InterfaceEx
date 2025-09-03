package PaymentSystem;

/**
 *
 * @author Yolanda Mackenzie
 */
// Abstract class
public abstract class Payment {
    public abstract void processPayment(double amount); // method to process payment
    public abstract String generateReceipt(); 
    
    public void refund(double amount) {
        System.out.println("Refunding amount: R" + amount);
    }
}




