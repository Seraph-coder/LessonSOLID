package ru.urfu.document;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Простая in-memory реализация {@link DocumentRepository}.
 *
 * @author Seraph-coder
 * @since 27.11.2025
 */
@Repository
public class InMemoryDocumentRepository implements DocumentRepository {

    private final List<Document> documents = new ArrayList<>();

    @Override
    public void save(Document document) {
        documents.add(document);
    }

    @Override
    public List<Document> findAll() {
        return List.copyOf(documents);
    }

    @Override
    public Optional<Document> findByIndex(int index) {
        if (index < 0 || index >= documents.size()) {
            return Optional.empty();
        }
        return Optional.of(documents.get(index));
    }

}
