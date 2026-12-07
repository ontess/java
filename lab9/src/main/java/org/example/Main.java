//2. Вывести все предложения заданного текста в порядке возрастания количества слов в каждом из них.
package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Collectors;

public class Main {

    private static final Logger LOGGER =
            LogManager.getLogger(Main.class);

    public static void main(String[] args) throws IOException {

        Path inputPath = Path.of("src/main/resources/input.txt");
        Path outputPath = Path.of("result.txt");

        LOGGER.info("Начало обработки текста");

        String text = Files.readString(
                inputPath,
                StandardCharsets.UTF_8
        );

        TextBook book = TextParser.parse(text);

        var sortedSentences = book.getSortedSentences();

        String result = sortedSentences.stream()
                .map(Sentence::getText)
                .collect(Collectors.joining(System.lineSeparator()));

        Files.writeString(
                outputPath,
                result,
                StandardCharsets.UTF_8
        );

        LOGGER.info("Количество предложений: {}",
                sortedSentences.size());

        LOGGER.info("Результат записан в файл: {}",
                outputPath.toAbsolutePath());

        LOGGER.info("Обработка текста завершена");
    }
}
