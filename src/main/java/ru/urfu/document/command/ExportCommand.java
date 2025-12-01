package ru.urfu.document.command;

import org.springframework.stereotype.Service;
import ru.urfu.document.Document;
import ru.urfu.document.DocumentService;
import ru.urfu.export.ExportService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.Scanner;



/**
 * Команда экспорта документа. Теперь делегирует логику экспорта в {@link ru.urfu.export.ExportService}.
 * <p>
 * Выбор реализации:
 * - Используем {@code ExportService} как Context паттерна "Стратегия".
 * - Плюсы: лёгкое добавление новых форматов (новый Exporter), тестируемость, SRP —
 * команда отвечает только за ввод/вывод и выбор формата, а ExportService — за запуск стратегии.
 *
 * @author Seraph-coder
 * @since 27.11.2025
 */
@Service
public class ExportCommand implements DocumentCommand {
    public static final Path OUTPUT_DIR = Path.of(System.getProperty("user.home"), "lessonSOLID");

    private final DocumentService documentService;
    private final ExportService exportService;

    public ExportCommand(DocumentService documentService, ExportService exportService) {
        this.documentService = documentService;
        this.exportService = exportService;
    }

    @Override
    public String getName() {
        return "export";
    }

    @Override
    public void execute() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите номер документа: ");
        int index = Integer.parseInt(scanner.nextLine());

        Optional<Document> documentOptional = documentService.getDocument(index);
        if (documentOptional.isEmpty()) {
            System.out.println("Нет документа с таким номером.");
            return;
        }

        Document document = documentOptional.get();

        System.out.print("Введите формат (txt/pdf): ");
        String format = scanner.nextLine().trim().toLowerCase();

        try {
            Files.createDirectories(OUTPUT_DIR);
        } catch (IOException e) {
            System.out.println("Ошибка создания директории: " + e);
            return;
        }

        Path outputPath = OUTPUT_DIR.resolve(document.name() + "." + format);

        try {
            exportService.export(format, outputPath.toString(), document.content());
            System.out.println("Экспорт выполнен: " + outputPath);
        } catch (Exception e) {
            System.out.println("Ошибка экспорта: " + e.getMessage());
        }
    }
}
