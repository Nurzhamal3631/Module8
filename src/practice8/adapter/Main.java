package practice8.adapter;

// Main.java
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Система логистики SkyTrack ===\n");

        IInternalDeliveryService service1 = DeliveryServiceFactory.getService("internal");
        IInternalDeliveryService service2 = DeliveryServiceFactory.getService("quickline");
        IInternalDeliveryService service3 = DeliveryServiceFactory.getService("ecoship");
        IInternalDeliveryService service4 = DeliveryServiceFactory.getService("stepexpress");

        service1.deliverOrder("ORD-101");
        System.out.println(service1.getDeliveryStatus("ORD-101") + "\n");

        service2.deliverOrder("ORD-202");
        System.out.println(service2.getDeliveryStatus("ORD-202") + "\n");

        service3.deliverOrder("ORD-303");
        System.out.println(service3.getDeliveryStatus("ORD-303") + "\n");

        service4.deliverOrder("ORD-404");
        System.out.println(service4.getDeliveryStatus("ORD-404") + "\n");
    }
}
