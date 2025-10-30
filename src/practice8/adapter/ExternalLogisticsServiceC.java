package practice8.adapter;

public class ExternalLogisticsServiceC {
    public boolean initiateDelivery(String uuid) {
        System.out.println("[StepExpress] Доставка для " + uuid + " активирована.");
        return true;
    }

    public String locate(String uuid) {
        return "StepExpress: Текущее местоположение — пункт выдачи №12.";
    }
}
