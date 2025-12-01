package ru.urfu.export;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Контекст/сервис для экспорта документов — реализует паттерн "Стратегия".
 * <p>
 * Плюсы:
 * - OCP: добавить новый формат — достаточно добавить новый бин {@code Exporter}.
 * - SRP: ExportService только выбирает стратегию и вызывает её, не занимается I/O напрямую.
 * - Testability: можно мокать ExportService или конкретный Exporter при тестировании.
 * - Encapsulation: логика выбора экспортёра инкапсулирована внутри класса.
 * Минусы:
 * - Усложнение кода за счёт дополнительного уровня абстракции.
 *
 * @author Seraph-coder
 * @since 27.11.2025
 */
@Component
public class ExportService {

    private final Map<String, Exporter> exporterMap = new HashMap<>();

    /**
     * Конструктор принимает список экспортёров и регистрирует их.
     */
    public ExportService(List<Exporter> exportersList) {
        for (Exporter exporter : exportersList) {
            exporterMap.put(exporter.getFormatName().toLowerCase(), exporter);
        }
    }

    /**
     * Экспортирует содержимое документа в указанный формат и путь.
     *
     * @param format     Формат экспорта (например, "PDF", "HTML").
     * @param outputPath Путь для сохранения экспортированного файла.
     * @param content    Содержимое документа для экспорта.
     * @throws IllegalArgumentException если формат неизвестен
     */
    public void export(String format, String outputPath, String content) {
        Exporter exporter = exporterMap.get(format.toLowerCase());

        if (exporter == null) {
            throw new IllegalArgumentException("Неизвестный формат экспорта: " + format);
        }

        try {
            exporter.export(outputPath, content);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при экспорте в формате " + format + ": " + e.getMessage(), e);
        }
    }
}
