//Задание 2: заменяем каждую букву её порядковым номером в алфавите
package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class TaskA1 {

    private static final Logger LOGGER =
            LogManager.getLogger(TaskA1.class);

    private static final Pattern LETTER_PATTERN =
            Pattern.compile("[А-Яа-яЁёA-Za-z]");

    public static int getLetterNumber(char letter) {
        letter = Character.toLowerCase(letter);

        String russianAlphabet = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
        String englishAlphabet = "abcdefghijklmnopqrstuvwxyz";

        int russianIndex = russianAlphabet.indexOf(letter);

        if (russianIndex != -1) {
            return russianIndex + 1;
        }

        int englishIndex = englishAlphabet.indexOf(letter);

        if (englishIndex != -1) {
            return englishIndex + 1;
        }

        return 0;
    }

    private static String formatResult(
            List<Character> letters,
            List<Integer> numbers) {

        String lettersLine = letters.stream()
                .map(String::valueOf)
                .map(letter -> String.format("%-2s", letter))
                .collect(Collectors.joining("  "));

        String numbersLine = numbers.stream()
                .map(number -> String.format("%-2d", number))
                .collect(Collectors.joining("  "));

        return lettersLine + "\n" + numbersLine;
    }

    public static String processWithString(String text) {

        if (text == null) {
            throw new IllegalArgumentException(
                    "Текст не может быть null");
        }

        String onlyLetters = text.replaceAll(
                "[^А-Яа-яЁёA-Za-z]", "");

        List<Character> letters = new ArrayList<>();
        List<Integer> numbers = new ArrayList<>();

        for (char letter : onlyLetters.toCharArray()) {
            letters.add(letter);
            numbers.add(getLetterNumber(letter));
        }

        String result = formatResult(letters, numbers);

        LOGGER.info("Задание A1 (String):\n{}", result);

        return result;
    }

    public static String processWithStream(String text) {

        if (text == null) {
            throw new IllegalArgumentException(
                    "Текст не может быть null");
        }

        List<Character> letters = LETTER_PATTERN
                .matcher(text)
                .results()
                .map(match -> match.group().charAt(0))
                .collect(Collectors.toList());

        List<Integer> numbers = letters.stream()
                .map(TaskA1::getLetterNumber)
                .collect(Collectors.toList());

        String result = formatResult(letters, numbers);

        LOGGER.info("Задание A1 (Stream):\n{}", result);

        return result;
    }
}
