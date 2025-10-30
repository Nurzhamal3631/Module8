package practice8.adapter;

public class ExternalLogisticsServiceA {
    public void shipItem(int itemId) {
        System.out.println("[QuickLine] Отправка товара ID " + itemId);
    }

    public String trackShipment(int shipmentId) {
        return "QuickLine: Отслеживание отправки #" + shipmentId + " — В пути";
    }
}
