package ru.urfu.document.command;

/**
 * Базовый интерфейс команды для работы с документами.
 *
 * @author Seraph-coder
 * @since 27.11.2025
 */
public interface DocumentCommand {
    /**
     * Получает имя команды.
     */
    String getName();

    /**
     * Выполняет команду.
     */
    void execute();
}
