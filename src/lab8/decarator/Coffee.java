package lab8.decarator;

public class Coffee implements IBeverage {
    @Override
    public double getCost() {
        return 50.0; // Базовая стоимость кофе
    }

    @Override
    public String getDescription() {
        return "Coffee";
    }
}
