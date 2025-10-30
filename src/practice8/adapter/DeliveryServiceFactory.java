package practice8.adapter;

public class DeliveryServiceFactory {
    public static IInternalDeliveryService getService(String type) {
        switch (type.toLowerCase()) {
            case "internal":
                return new InternalDeliveryService();
            case "quickline":
                return new LogisticsAdapterA();
            case "ecoship":
                return new LogisticsAdapterB();
            case "stepexpress":
                return new LogisticsAdapterC();
            default:
                throw new IllegalArgumentException("Неизвестный тип службы: " + type);
        }
    }
}
