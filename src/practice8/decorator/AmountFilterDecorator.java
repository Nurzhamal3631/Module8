package practice8.decorator;

 // Новый декоратор
public class AmountFilterDecorator extends ReportDecorator {
    private int minAmount;

    public AmountFilterDecorator(IReport wrappee, int minAmount) {
        super(wrappee);
        this.minAmount = minAmount;
    }

    @Override
    public String generate() {
        String report = super.generate();
        return report + "\n[Фильтрация по сумме заказа: > " + minAmount + " ₸]";
    }
}
