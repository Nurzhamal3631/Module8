package lab8.adapter;

public class ExternalPaymentSystemA {
    public void makePayment(double amount) {
        System.out.println("🌍 Making payment of " + amount + "₸ via External Payment System A (PayQuick).");
    }

    public void makeRefund(double amount) {
        System.out.println("🌍 Making refund of " + amount + "₸ via External Payment System A (PayQuick).");
    }
}

