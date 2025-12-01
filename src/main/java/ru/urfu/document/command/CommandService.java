package ru.urfu.document.command;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;

/**
 * Сервис для управления и выполнения команд над документами.
 * Реализован также по паттерну Команда (Command) для простого добавления новых команд.
 * <p>
 * Предоставляет API для выполнения команд и получения списка доступных имён.
 * Плюсы:
 * - OCP: добавление новой команды не требует изменений в CommandService;
 * - SRP: класс отвечает только за управление командами;
 * - Encapsulation: логика регистрации/выполнения команд инкапсулирована внутри класса.
 *
 * @author Seraph-coder
 * @since 27.11.2025
 */
@Component
public class CommandService {
    private final Map<String, DocumentCommand> commandMap = new HashMap<>();

    /**
     * Конструктор принимает список команд и регистрирует их по имени.
     */
    @Autowired
    public CommandService(List<DocumentCommand> commands) {
        if (commands == null) return;
        for (DocumentCommand command : commands) {
            commandMap.put(command.getName(), command);
        }
    }

    /**
     * Выполняет команду по имени.
     */
    public void executeCommand(String commandName) {
        DocumentCommand command = commandMap.get(commandName);
        if (command == null) {
            System.out.println("Неизвестная команда: " + commandName);
        } else {
            command.execute();
        }
    }

    /**
     * Возвращает копию множества доступных имён команд.
     */
    public Set<String> getCommandNames() {
        return new HashSet<>(commandMap.keySet());
    }
}
