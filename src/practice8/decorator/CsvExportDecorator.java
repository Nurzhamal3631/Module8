package practice8.decorator;

public class CsvExportDecorator extends ReportDecorator {
    public CsvExportDecorator(IReport wrappee) {
        super(wrappee);
    }

    @Override
    public String generate() {
        String report = super.generate();
        return report + "\n[Отчет экспортирован в CSV]";
    }
}
