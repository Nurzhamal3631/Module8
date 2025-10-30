package homework8.adapter;

public class QiwiPaymentAdapter implements IPaymentProcessor {
    private QiwiPaymentSystem qiwiSystem;

    public QiwiPaymentAdapter(QiwiPaymentSystem qiwiSystem) {
        this.qiwiSystem = qiwiSystem;
    }

    @Override
    public void processPayment(double amount) {
        qiwiSystem.sendMoney(amount);
    }
}
