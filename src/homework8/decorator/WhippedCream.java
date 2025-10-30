package homework8.decorator;

public class WhippedCream extends BeverageDecorator {
    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", со взбитыми сливками";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 180;
    }
}
