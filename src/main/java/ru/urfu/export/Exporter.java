package ru.urfu.export;

import com.itextpdf.text.DocumentException;

import java.io.IOException;

/**
 * Базовый интерфейс для экспортёров документов.
 *
 * @author Seraph-coder
 * @since 21.11.2025
 */
public interface Exporter {
    /**
     * Возвращает имя формата экспорта.
     */
    String getFormatName();

    /**
     * Экспортирует содержимое документа в указанный путь.
     *
     * @param outputPath Путь для сохранения экспортированного файла.
     * @param content    Содержимое документа для экспорта.
     * @throws IOException       Если произошла ошибка при записи файла.
     * @throws DocumentException Если произошла ошибка при создании документа.
     */
    void export(String outputPath, String content) throws DocumentException, IOException;
}
