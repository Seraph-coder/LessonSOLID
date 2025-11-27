package ru.urfu.document.command;

import org.springframework.stereotype.Component;
import ru.urfu.document.DocumentService;

import java.util.Scanner;

/**
 * Команда создания документа.
 *
 * @author Seraph-coder
 * @since 27.11.2025
 */
@Component
public class CreateCommand implements DocumentCommand {
    private final DocumentService documentService;

    public CreateCommand(DocumentService documentService) {
        this.documentService = documentService;
    }

    @Override
    public String getName() {
        return "create";
    }

    @Override
    public void execute() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите имя документа: ");
        String name = scanner.nextLine().trim();

        System.out.println("Введите содержимое документа (пустая строка — завершить ввод):");

        StringBuilder content = new StringBuilder();
        while (true) {
            String line = scanner.nextLine();
            if (line.isEmpty()) break;
            content.append(line).append(System.lineSeparator());
        }

        documentService.createDocument(name, content.toString());

        System.out.println("Документ создан и сохранён в памяти.");
    }
}
