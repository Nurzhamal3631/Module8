package practice8.decorator;

import java.util.List;
import java.util.Arrays;

public class SalesReport implements IReport {
    private List<String> sales = Arrays.asList(
            "2025-10-01 | Тоник для лица | 8200 ₸",
            "2025-10-03 | Бамбуковая щётка | 1500 ₸",
            "2025-10-04 | Эко-сумка | 3200 ₸",
            "2025-10-05 | Натуральное мыло | 2100 ₸"
    );

    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder("=== Отчет по продажам EcoWave ===\n");
        for (String s : sales) {
            sb.append(s).append("\n");
        }
        return sb.toString();
    }
}
