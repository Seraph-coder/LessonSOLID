package ru.urfu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ru.urfu.document.command.CommandService;

import java.nio.file.Path;
import java.util.Scanner;

/**
 * Главный класс консольного приложения — диспетчер команд.
 *<p>
 * Реализация: использует {@link CommandService} для получения списка команд и их выполнения.
 * Это повышает инкапсуляцию: ConsoleApp не знает о конкретных командах, он только делегирует.
 *<p>
 * Плюсы:
 * - SRP: класс отвечает только за ввод и делегирование команд;
 * - OCP: добавление новой команды не требует изменений в ConsoleApp;
 * - Encapsulation: логика регистрации/выполнения команд инкапсулирована в CommandService.
 * - Testability: можно мокать CommandService при тестировании ConsoleApp.
 */
@SpringBootApplication
public class ConsoleApp implements CommandLineRunner {

    public static final Path OUTPUT_DIR = Path.of(System.getProperty("user.home"), "lessonSOLID");

    private final Scanner scanner = new Scanner(System.in);
    private final CommandService commandService;

    @Autowired
    public ConsoleApp(CommandService commandService) {
        this.commandService = commandService;
    }

    /**
     * Точка входа приложения.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        SpringApplication.run(ConsoleApp.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("=== Консольное приложение ===");

        while (true) {
            System.out.println("\nКоманды: " + String.join(", ", commandService.getCommandNames()) + ", exit");
            System.out.print("> ");
            String cmd = scanner.nextLine().trim();

            if ("exit".equals(cmd)) return;

            commandService.executeCommand(cmd);
        }
    }
}
