package ru.urfu.document.command;

import org.springframework.stereotype.Service;
import ru.urfu.document.Document;
import ru.urfu.document.DocumentService;

import java.util.List;

/**
 * Команда экспорта документа в txt или pdf файл.
 *
 * @author Seraph-coder
 * @since 27.11.2025
 */
@Service
public class ListCommand implements DocumentCommand {
    private final DocumentService documentService;

    public ListCommand(DocumentService documentService) {
        this.documentService = documentService;
    }

    @Override
    public String getName() {
        return "list";
    }

    @Override
    public void execute() {
        List<Document> documents = documentService.list();
        if (documents.isEmpty()) {
            System.out.println("Документов нет");
            return;
        }
        int i = 0;
        for (Document doc : documents) {
            System.out.println(i + ": " + doc.name());
            i++;
        }
    }
}
