package homework8.decorator;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ☕ КАФЕ BEANCLOUD ===\n");

        // Заказ 1: Эспрессо с молоком и сиропом
        Beverage order1 = new Espresso();
        order1 = new Milk(order1);
        order1 = new VanillaSyrup(order1);
        System.out.println(order1.getDescription() + " — " + order1.getCost() + "₸");

        // Заказ 2: Чай с карамелью и сливками
        Beverage order2 = new Tea();
        order2 = new CaramelDrizzle(order2);
        order2 = new WhippedCream(order2);
        System.out.println(order2.getDescription() + " — " + order2.getCost() + "₸");

        // Заказ 3: Мокка с молоком, сливками и ванилью
        Beverage order3 = new Mocha();
        order3 = new Milk(order3);
        order3 = new WhippedCream(order3);
        order3 = new VanillaSyrup(order3);
        System.out.println(order3.getDescription() + " — " + order3.getCost() + "₸");
    }
}
