package practice8.decorator;

public class DateFilterDecorator extends ReportDecorator {
    private String startDate;
    private String endDate;

    public DateFilterDecorator(IReport wrappee, String startDate, String endDate) {
        super(wrappee);
        this.startDate = startDate;
        this.endDate = endDate;
    }

    @Override
    public String generate() {
        String report = super.generate();
        return report + "\n[Фильтрация по датам: " + startDate + " — " + endDate + "]";
    }
}
