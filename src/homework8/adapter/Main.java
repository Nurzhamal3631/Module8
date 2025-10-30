package homework8.adapter;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 🛍️ СИСТЕМА ОПЛАТЫ SMARTSHOP ===\n");

        // Используем внутренний процессор (PayPal)
        IPaymentProcessor paypalProcessor = new PayPalPaymentProcessor();
        paypalProcessor.processPayment(1500);

        StripePaymentService stripeService = new StripePaymentService();
        IPaymentProcessor stripeAdapter = new StripePaymentAdapter(stripeService);
        stripeAdapter.processPayment(2450);
        QiwiPaymentSystem qiwi = new QiwiPaymentSystem();
        IPaymentProcessor qiwiAdapter = new QiwiPaymentAdapter(qiwi);
        qiwiAdapter.processPayment(980);

        System.out.println("\nВсе транзакции выполнены успешно ✅");
    }
}

