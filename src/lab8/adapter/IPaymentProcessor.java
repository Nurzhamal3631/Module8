package lab8.adapter;

public interface IPaymentProcessor {
    void processPayment(double amount);
    void refundPayment(double amount);
}
