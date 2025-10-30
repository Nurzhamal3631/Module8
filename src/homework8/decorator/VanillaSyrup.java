package homework8.decorator;

public class VanillaSyrup extends BeverageDecorator {
    public VanillaSyrup(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", с ванильным сиропом";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 200;
    }
}