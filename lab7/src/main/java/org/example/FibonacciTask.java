//14. Определить, является ли число элементом Фибоначчи с помощью лямбда выражений.
package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.function.IntPredicate;

public class FibonacciTask {

    private static final Logger logger =
            LogManager.getLogger(FibonacciTask.class);

    @FunctionalInterface
    interface NumberChecker {
        boolean check(int number);
    }

    public static boolean checkCustom(int number) {

        NumberChecker checker = n -> {
            if (n < 0) {
                return false;
            }

            long first = 0;
            long second = 1;

            while (first < n) {
                long temp = first + second;
                first = second;
                second = temp;
            }

            return first == n;
        };

        boolean result = checker.check(number);

        logger.info("Проверка числа {} на принадлежность к Фибоначчи: {}",
                number, result);

        return result;
    }

    public static boolean checkStandard(int number) {

        IntPredicate checker = n -> {
            if (n < 0) {
                return false;
            }

            long first = 0;
            long second = 1;

            while (first < n) {
                long temp = first + second;
                first = second;
                second = temp;
            }

            return first == n;
        };

        boolean result = checker.test(number);

        logger.info("Проверка числа {} на принадлежность к Фибоначчи: {}",
                number, result);

        return result;
    }
}
