package lab8.decarator;
public class Main {
    public static void main(String[] args) {

        System.out.println("=== КАФЕ' ===\n");
        IBeverage beverage = new Coffee();
        System.out.println(beverage.getDescription() + " : " + beverage.getCost() + "₸");
        beverage = new MilkDecorator(beverage);
        System.out.println(beverage.getDescription() + " : " + beverage.getCost() + "₸");
        beverage = new SugarDecorator(beverage);
        System.out.println(beverage.getDescription() + " : " + beverage.getCost() + "₸");
        beverage = new ChocolateDecorator(beverage);
        System.out.println(beverage.getDescription() + " : " + beverage.getCost() + "₸");
        beverage = new VanillaDecorator(beverage);
        System.out.println(beverage.getDescription() + " : " + beverage.getCost() + "₸");

        System.out.println("\nВаш заказ готов! ☕");
        System.out.println("Итог: " + beverage.getDescription());
        System.out.println("К оплате: " + beverage.getCost() + "₸");
    }
}

