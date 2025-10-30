package practice8.adapter;

public class ExternalLogisticsServiceB {
    public void sendPackage(String packageInfo) {
        System.out.println("[EcoShip] Отправка посылки: " + packageInfo);
    }

    public String checkPackageStatus(String trackingCode) {
        return "EcoShip: Статус " + trackingCode + " — На складе получателя";
    }
}
