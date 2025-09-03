package PaymentSystem;


// Subclass for Credit Card Payment
class CreditCardPayment extends Payment {
    private double amount;

    @Override
    public void processPayment(double amount) {
        this.amount = amount;
        validateCard();
        System.out.println("Processing credit card payment of R" + amount);
    }

    @Override
    public String generateReceipt() {
        return "Credit Card Payment Receipt for R" + amount;
    }
     // Additional method
    public void validateCard() {
        System.out.println("Validating credit card information...");
    }
}