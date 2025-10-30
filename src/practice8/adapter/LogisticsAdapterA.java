package practice8.adapter;

public class LogisticsAdapterA implements IInternalDeliveryService {
    private ExternalLogisticsServiceA serviceA = new ExternalLogisticsServiceA();

    @Override
    public void deliverOrder(String orderId) {
        int itemId = orderId.hashCode();
        serviceA.shipItem(itemId);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        int shipmentId = orderId.hashCode();
        return serviceA.trackShipment(shipmentId);
    }
}
