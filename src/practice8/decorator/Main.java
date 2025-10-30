package practice8.decorator;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Пример 1: Продажи с фильтрацией и экспортом ===");
        IReport salesReport = new SalesReport();
        salesReport = new DateFilterDecorator(salesReport, "2025-10-01", "2025-10-05");
        salesReport = new AmountFilterDecorator(salesReport, 2000);
        salesReport = new SortingDecorator(salesReport, "цене");
        salesReport = new CsvExportDecorator(salesReport);

        System.out.println(salesReport.generate());

        System.out.println("\n=== Пример 2: Пользователи с сортировкой и PDF ===");
        IReport userReport = new UserReport();
        userReport = new SortingDecorator(userReport, "активности");
        userReport = new PdfExportDecorator(userReport);

        System.out.println(userReport.generate());
    }
}
