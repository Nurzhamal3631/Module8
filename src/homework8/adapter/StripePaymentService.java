package homework8.adapter;

public class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("💳 Транзакция на сумму " + totalAmount + "₸ выполнена через Stripe.");
    }
}
