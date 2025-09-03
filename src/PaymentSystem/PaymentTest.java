package PaymentSystem;

public class PaymentTest {
    public static void main(String[] args) {
        Payment creditCard = new CreditCardPayment();
        Payment paypal = new PayPalPayment();

        // Test Credit Card Payment
        creditCard.processPayment(200);
        System.out.println(creditCard.generateReceipt());
        creditCard.refund(50);

        System.out.println("-------------------");

        // Test PayPal Payment
        paypal.processPayment(150);
        System.out.println(paypal.generateReceipt());
        paypal.refund(30);
    }
}
