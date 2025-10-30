package lab8.adapter;

public class PaymentSelector {
    public static IPaymentProcessor selectProcessor(String region) {
        switch (region) {
            case "KZ":
                return new InternalPaymentProcessor();
            case "US":
                return new PaymentAdapterA(new ExternalPaymentSystemA());
            case "EU":
                return new PaymentAdapterB(new ExternalPaymentSystemB());
            default:
                System.out.println("❗ Unknown region, using internal processor by default.");
                return new InternalPaymentProcessor();
        }
    }
}

