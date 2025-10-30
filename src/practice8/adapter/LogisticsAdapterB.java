package practice8.adapter;

public class LogisticsAdapterB implements IInternalDeliveryService {
    private ExternalLogisticsServiceB serviceB = new ExternalLogisticsServiceB();

    @Override
    public void deliverOrder(String orderId) {
        serviceB.sendPackage("Package Info: " + orderId);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return serviceB.checkPackageStatus("TRK-" + orderId);
    }
}
