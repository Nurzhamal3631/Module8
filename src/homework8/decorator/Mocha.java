package homework8.decorator;

public class Mocha implements Beverage {
    @Override
    public String getDescription() {
        return "Мокка";
    }

    @Override
    public double getCost() {
        return 890;
    }
}