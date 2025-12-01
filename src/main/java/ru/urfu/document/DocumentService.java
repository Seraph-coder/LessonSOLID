package ru.urfu.document;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Сервис для управления документами. Делегирует хранение DocumentRepository.
 * Плюсы:
 * - SRP: класс отвечает только за логику управления документами
 * - OCP: можно менять реализацию репозитория без изменений в сервисе
 * - Encapsulation: логика управления документами инкапсулирована внутри класса
 * - Testability: можно мокать репозиторий при тестировании сервиса
 * - Дополнительный уровень абстракции, который может усложнить понимание кода.
 * Выбор реализации зависит от требований приложения и контекста использования, я посчитал,
 * что в данном случае плюсы перевешивают минусы.
 */
@Service
public class DocumentService {

    private final DocumentRepository repository;

    @Autowired
    public DocumentService(DocumentRepository repository) {
        Objects.requireNonNull(repository, "repository не может быть null");
        this.repository = repository;
    }

    /**
     * Импортирует текстовый файл и добавляет его как документ в память.
     *
     * @throws IOException если файл не найден или не удаётся прочитать
     */
    public void importTxt(String pathStr) throws IOException {
        Path path = Path.of(pathStr);

        if (!Files.exists(path)) {
            throw new IOException("Файл не найден: " + path);
        }

        String content = Files.readString(path);
        repository.save(new Document(path.getFileName().toString(), content));
        System.out.println("Документ импортирован: " + path.getFileName());
    }

    /**
     * Возвращает список всех импортированных документов.
     */
    public List<Document> list() {
        return repository.findAll();
    }

    /**
     * Возвращает документ по индексу.
     */
    public Optional<Document> getDocument(int index) {
        return repository.findByIndex(index);
    }

    /**
     * Создаёт документ по имени и содержимому и сохраняет его в репозиторий.
     */
    public void createDocument(String name, String content) {
        repository.save(new Document(name, content));
    }
}