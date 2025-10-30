package practice8.decorator;

public class SortingDecorator extends ReportDecorator {
    private String sortField;

    public SortingDecorator(IReport wrappee, String sortField) {
        super(wrappee);
        this.sortField = sortField;
    }

    @Override
    public String generate() {
        String report = super.generate();
        return report + "\n[Сортировка по: " + sortField + "]";
    }
}
