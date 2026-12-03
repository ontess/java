//Задание 17: находим первую подстроку максимальной длины, не содержащую букв.
package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TaskA2 {

    private static final Logger LOGGER =
            LogManager.getLogger(TaskA2.class);

    private static final Pattern NON_LETTERS =
            Pattern.compile("[^А-Яа-яЁёA-Za-z]+");

    public static String findWithString(String text) {

        if (text == null) {
            throw new IllegalArgumentException(
                    "Текст не может быть null");
        }

        Matcher matcher = NON_LETTERS.matcher(text);

        String longest = "";

        while (matcher.find()) {

            String current = matcher.group();

            if (current.length() > longest.length()) {
                longest = current;
            }
        }

        LOGGER.info(
                "Задание A2 (String). Найденная подстрока: [{}]",
                longest
        );

        return longest;
    }

    public static String findWithStream(String text) {

        if (text == null) {
            throw new IllegalArgumentException(
                    "Текст не может быть null");
        }

        String result = NON_LETTERS.matcher(text)
                .results()
                .map(MatchResult::group)
                .reduce(
                        "",
                        (first, second) ->
                                second.length() > first.length()
                                        ? second
                                        : first
                );

        LOGGER.info(
                "Задание A2 (Stream). Найденная подстрока: [{}]",
                result
        );

        return result;
    }
}
