package lab8.adapter;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 🛒 SHOPVERSE PAYMENT SYSTEM ===\n");

        // Пример 1: Казахстан — внутренняя система
        IPaymentProcessor kzProcessor = PaymentSelector.selectProcessor("KZ");
        kzProcessor.processPayment(10000);
        kzProcessor.refundPayment(2000);

        System.out.println();

        // Пример 2: США — внешняя система A (PayQuick)
        IPaymentProcessor usProcessor = PaymentSelector.selectProcessor("US");
        usProcessor.processPayment(25000);
        usProcessor.refundPayment(10000);

        System.out.println();

        // Пример 3: Европа — внешняя система B (TransFast)
        IPaymentProcessor euProcessor = PaymentSelector.selectProcessor("EU");
        euProcessor.processPayment(45000);
        euProcessor.refundPayment(15000);

        System.out.println();

        // Пример 4: Неизвестный регион
        IPaymentProcessor unknownProcessor = PaymentSelector.selectProcessor("JP");
        unknownProcessor.processPayment(12000);
        unknownProcessor.refundPayment(5000);
    }
}

