package practice8.adapter;

public class LogisticsAdapterC implements IInternalDeliveryService {
    private ExternalLogisticsServiceC serviceC = new ExternalLogisticsServiceC();

    @Override
    public void deliverOrder(String orderId) {
        serviceC.initiateDelivery(orderId);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return serviceC.locate(orderId);
    }
}
