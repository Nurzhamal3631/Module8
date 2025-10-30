package homework8.decorator;

public class Tea implements Beverage {
    @Override
    public String getDescription() {
        return "Чёрный чай";
    }

    @Override
    public double getCost() {
        return 550;
    }
}
