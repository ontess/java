package org.example;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class NumberProcessor {

    public List<NumberRecord> readNumbers(Path path)
            throws IOException, InvalidNumberDataException {

        if (!Files.exists(path)) {
            throw new java.nio.file.NoSuchFileException(
                    path.toString()
            );
        }

        List<String> lines = Files.readAllLines(
                path,
                StandardCharsets.UTF_8
        );

        List<NumberRecord> numbers = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++) {

            String line = lines.get(i).trim();

            if (line.isEmpty()) {
                continue;
            }

            numbers.add(parseLine(line, i + 1));
        }

        if (numbers.isEmpty()) {
            throw new InvalidNumberDataException(
                    "В файле отсутствуют записи с числами"
            );
        }

        return numbers;
    }

    private NumberRecord parseLine(String line, int lineNumber)
            throws InvalidNumberDataException {

        String[] parts = line.split(";", -1);

        if (parts.length != 2
                || parts[0].isBlank()
                || parts[1].isBlank()) {

            throw new InvalidNumberDataException(
                    "Некорректная запись в строке "
                            + lineNumber
                            + ": "
                            + line
            );
        }

        String localeName = parts[0].trim();
        String numberText = parts[1].trim();

        Locale locale;

        try {
            locale = new Locale.Builder()
                    .setLanguageTag(localeName)
                    .build();

            if (locale.getLanguage().isEmpty()) {
                throw new IllegalArgumentException(
                        "Не указана локаль"
                );
            }

        } catch (java.util.IllformedLocaleException |
                 IllegalArgumentException e) {

            throw new InvalidNumberDataException(
                    "Некорректная локаль в строке "
                            + lineNumber
                            + ": "
                            + localeName,
                    e
            );
        }

        double value = parseNumber(
                numberText,
                locale,
                lineNumber
        );

        return new NumberRecord(
                locale,
                numberText,
                value
        );
    }

    private double parseNumber(
            String numberText,
            Locale locale,
            int lineNumber
    ) throws InvalidNumberDataException {

        NumberFormat numberFormat =
                NumberFormat.getNumberInstance(locale);

        if (!(numberFormat instanceof DecimalFormat decimalFormat)) {
            throw new InvalidNumberDataException(
                    "Не удалось создать формат числа для локали "
                            + locale
            );
        }

        decimalFormat.setGroupingUsed(false);

        decimalFormat.setParseBigDecimal(true);

        ParsePosition position = new ParsePosition(0);

        Number parsed = decimalFormat.parse(
                numberText,
                position
        );

        if (!(parsed instanceof BigDecimal decimal)
                || position.getIndex() != numberText.length()) {

            throw new InvalidNumberDataException(
                    "Некорректное число в строке "
                            + lineNumber
                            + ": "
                            + numberText
            );
        }

        double value = decimal.doubleValue();

        if (!Double.isFinite(value)
                || (value == 0.0 && decimal.signum() != 0)) {

            throw new InvalidNumberDataException(
                    "Число выходит за допустимый диапазон double "
                            + "в строке "
                            + lineNumber
                            + ": "
                            + numberText
            );
        }

        return value;
    }

    public Statistics calculate(List<NumberRecord> numbers)
            throws InvalidNumberDataException {

        if (numbers == null || numbers.isEmpty()) {
            throw new InvalidNumberDataException(
                    "Нет чисел для вычисления"
            );
        }

        double sum = 0.0;

        for (NumberRecord number : numbers) {
            sum += number.getValue();

            if (!Double.isFinite(sum)) {
                throw new InvalidNumberDataException(
                        "Переполнение при вычислении суммы"
                );
            }
        }

        double average = sum / numbers.size();

        return new Statistics(sum, average, numbers.size());
    }

    public record Statistics(
            double sum,
            double average,
            int count
    ) {
    }
}
