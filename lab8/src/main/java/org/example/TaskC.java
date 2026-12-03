//Задание: удаляем самую длинную подстроку, которая начинается и заканчивается одинаковым символом.
package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.stream.IntStream;
import java.util.regex.Pattern;

public class TaskC {

    private static final Logger LOGGER =
            LogManager.getLogger(TaskC.class);

    private static final Pattern SAME_ENDS =
            Pattern.compile("^(.).*\\1$");

    private static boolean hasSameEnds(String substring) {
        return SAME_ENDS.matcher(substring).matches();
    }

    private static String removeFoundSubstring(
            String text, int start, int length) {

        if (start == -1) {
            return text;
        }

        return text.substring(0, start)
                + text.substring(start + length);
    }

    public static String removeWithString(String text) {

        if (text == null) {
            throw new IllegalArgumentException(
                    "Текст не может быть null");
        }

        int bestStart = -1;
        int bestLength = 0;

        for (int i = 0; i < text.length(); i++) {

            for (int j = text.length(); j > i; j--) {

                String current = text.substring(i, j);

                if (current.length() > bestLength
                        && hasSameEnds(current)) {

                    bestStart = i;
                    bestLength = current.length();
                }
            }
        }

        String result = removeFoundSubstring(
                text, bestStart, bestLength);

        LOGGER.info("Задание C (String). Результат: {}", result);

        return result;
    }

    public static String removeWithStream(String text) {

        if (text == null) {
            throw new IllegalArgumentException(
                    "Текст не может быть null");
        }

        int[] best = IntStream.range(0, text.length())
                .boxed()
                .flatMap(i -> IntStream.range(
                                i + 1, text.length() + 1)
                        .mapToObj(j -> new int[]{i, j}))
                .filter(pair -> pair[1] - pair[0] > 1)
                .filter(pair -> hasSameEnds(
                        text.substring(pair[0], pair[1]))).min((a, b) -> {

                    int lengthA = a[1] - a[0];
                    int lengthB = b[1] - b[0];

                    int comparison = Integer.compare(
                            lengthB, lengthA);

                    if (comparison != 0) {
                        return comparison;
                    }

                    return Integer.compare(a[0], b[0]);
                })
                .orElse(new int[]{-1, -1});

        int start = best[0];

        int length = start == -1
                ? 0
                : best[1] - best[0];

        String result = removeFoundSubstring(
                text, start, length);

        LOGGER.info("Задание C (Stream). Результат: {}", result);

        return result;
    }
}
