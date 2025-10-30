package homework8.decorator;

public class CaramelDrizzle extends BeverageDecorator {
    public CaramelDrizzle(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", с карамельной подливкой";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 220;
    }
}