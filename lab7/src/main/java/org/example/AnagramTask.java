//2. Определить, являются ли слова анаграммами,
// т.е. можно ли из одного слова составить другое перестановкой букв.
package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.function.BiPredicate;

public class AnagramTask {

    private static final Logger logger =
            LogManager.getLogger(AnagramTask.class);


    @FunctionalInterface
    interface AnagramChecker {
        boolean check(String first, String second);
    }

    public static boolean checkCustom(String first, String second) {

        AnagramChecker checker = (word1, word2) -> {
            if (word1 == null || word2 == null) {
                return false;
            }

            char[] chars1 = word1.toLowerCase().toCharArray();
            char[] chars2 = word2.toLowerCase().toCharArray();

            Arrays.sort(chars1);
            Arrays.sort(chars2);

            return Arrays.equals(chars1, chars2);
        };

        boolean result = checker.check(first, second);

        logger.info("Проверка анаграммы (собственный интерфейс): {}",
                result);

        return result;
    }

    public static boolean checkStandard(String first, String second) {

        BiPredicate<String, String> checker = (word1, word2) -> {
            if (word1 == null || word2 == null) {
                return false;
            }

            char[] chars1 = word1.toLowerCase().toCharArray();
            char[] chars2 = word2.toLowerCase().toCharArray();

            Arrays.sort(chars1);
            Arrays.sort(chars2);

            return Arrays.equals(chars1, chars2);
        };

        boolean result = checker.test(first, second);

        logger.info("Проверка анаграммы (стандартный интерфейс): {}",
                result);

        return result;
    }
}
