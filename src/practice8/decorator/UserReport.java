package practice8.decorator;

import java.util.List;
import java.util.Arrays;

public class UserReport implements IReport {
    private List<String> users = Arrays.asList(
            "Айгуль | Алматы | Активный покупатель",
            "Жанат | Шымкент | Новый пользователь",
            "Камилла | Астана | Повторные заказы",
            "Нуржан | Кокшетау | Неактивен"
    );

    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder("=== Отчет по пользователям EcoWave ===\n");
        for (String u : users) {
            sb.append(u).append("\n");
        }
        return sb.toString();
    }
}
