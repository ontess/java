package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {

    private static final Logger LOGGER =
            LogManager.getLogger(Main.class);

    public static void main(String[] args) {

        Path inputPath = Path.of(
                "src/main/resources/input.txt"
        );

        Path outputPath = Path.of("result.txt");

        NumberProcessor processor = new NumberProcessor();

        try {
            LOGGER.info("Начало обработки файла");

            List<NumberRecord> numbers =
                    processor.readNumbers(inputPath);

            NumberProcessor.Statistics statistics =
                    processor.calculate(numbers);

            String result = """
                    Количество чисел: %d
                    Сумма: %s
                    Среднее значение: %s
                    """.formatted(
                    statistics.count(),
                    statistics.sum(),
                    statistics.average()
            );

            Files.writeString(
                    outputPath,
                    result,
                    StandardCharsets.UTF_8
            );

            LOGGER.info("Количество прочитанных чисел: {}",
                    statistics.count());

            LOGGER.info("Сумма: {}", statistics.sum());

            LOGGER.info("Среднее значение: {}",
                    statistics.average());

            LOGGER.info("Результат записан в: {}",
                    outputPath.toAbsolutePath());

        } catch (InvalidNumberDataException e) {

            LOGGER.error("Ошибка обработки данных: {}",
                    e.getMessage());

        } catch (IOException e) {

            LOGGER.error("Ошибка работы с файлом: {}",
                    e.getMessage());

        } catch (OutOfMemoryError e) {

            LOGGER.error(
                    "Недостаточно памяти для выполнения программы"
            );

        }
    }
}
