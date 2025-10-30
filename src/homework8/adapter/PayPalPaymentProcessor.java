package homework8.adapter;

public class PayPalPaymentProcessor implements IPaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("✅ Оплата " + amount + "₸ через PayPal успешно выполнена.");
    }
}
