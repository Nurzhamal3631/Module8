package practice8.adapter;

import java.util.HashMap;
import java.util.Map;

public class InternalDeliveryService implements IInternalDeliveryService {
    private Map<String, String> orderStatuses = new HashMap<>();

    @Override
    public void deliverOrder(String orderId) {
        orderStatuses.put(orderId, "Доставка начата через внутреннюю службу.");
        System.out.println("[Internal] Заказ " + orderId + " передан в доставку через SkyTrack Internal.");
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return orderStatuses.getOrDefault(orderId, "Информация недоступна.");
    }
}
