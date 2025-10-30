package lab8.adapter;

public class ExternalPaymentSystemB {
    public void sendPayment(double amount) {
        System.out.println("🌐 Sending payment of " + amount + "₸ via External Payment System B (TransFast).");
    }

    public void processRefund(double amount) {
        System.out.println("🌐 Processing refund of " + amount + "₸ via External Payment System B (TransFast).");
    }
}
