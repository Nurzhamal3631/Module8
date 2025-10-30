package practice8.decorator;

public class PdfExportDecorator extends ReportDecorator {
    public PdfExportDecorator(IReport wrappee) {
        super(wrappee);
    }

    @Override
    public String generate() {
        String report = super.generate();
        return report + "\n[Отчет экспортирован в PDF]";
    }
}
