package lab8.adapter;

public class InternalPaymentProcessor implements IPaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("💳 Processing payment of " + amount + "₸ via Internal Payment System.");
    }

    @Override
    public void refundPayment(double amount) {
        System.out.println("↩️ Refunding payment of " + amount + "₸ via Internal Payment System.");
    }
}
