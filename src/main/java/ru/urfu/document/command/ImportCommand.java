package ru.urfu.document.command;

import org.springframework.stereotype.Service;
import ru.urfu.document.DocumentService;

import java.io.IOException;
import java.util.Scanner;

/**
 * Команда импорта документа из txt файла.
 *
 * @author Seraph-coder
 * @since 27.11.2025
 */
@Service
public class ImportCommand implements DocumentCommand {
    private final DocumentService documentService;

    public ImportCommand(DocumentService documentService) {
        this.documentService = documentService;
    }

    @Override
    public String getName() {
        return "import";
    }

    @Override
    public void execute() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите путь к txt файлу: ");
        String path = scanner.nextLine();

        try {
            documentService.importTxt(path);
        } catch (IOException e) {
            System.out.println("Ошибка импорта: " + e.getMessage());
        }
    }
}
