package homework8.decorator;

public class Milk extends BeverageDecorator {
    public Milk(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", с молоком";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 150;
    }
}
