//26. С помощью генераторов вывести первые N простых чисел.
package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class PrimeNumbersTask {

    private static final Logger logger =
            LogManager.getLogger(PrimeNumbersTask.class);

    @FunctionalInterface
    interface PrimeNumberGenerator {
        int next();
    }

    private static boolean isPrime(int number) {

        if (number < 2) {
            return false;
        }

        for (int i = 2; i <= number / i; i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static PrimeNumberGenerator createCustomGenerator() {

        int[] candidate = {2};

        return () -> {
            while (!isPrime(candidate[0])) {
                candidate[0]++;
            }

            int result = candidate[0];
            candidate[0]++;

            return result;
        };
    }

    public static Supplier<Integer> createStandardGenerator() {

        int[] candidate = {2};

        return () -> {
            while (!isPrime(candidate[0])) {
                candidate[0]++;
            }

            int result = candidate[0];
            candidate[0]++;

            return result;
        };
    }

    public static List<Integer> generateCustom(int n) {

        if (n < 0) {
            throw new IllegalArgumentException(
                    "Количество чисел не может быть отрицательным");
        }

        PrimeNumberGenerator generator = createCustomGenerator();

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            result.add(generator.next());
        }

        logger.info("Сгенерировано {} простых чисел: {}", n, result);

        return result;
    }

    public static List<Integer> generateStandard(int n) {

        if (n < 0) {
            throw new IllegalArgumentException(
                    "Количество чисел не может быть отрицательным");
        }

        Supplier<Integer> generator = createStandardGenerator();

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            result.add(generator.get());
        }

        logger.info("Сгенерировано {} простых чисел: {}", n, result);

        return result;
    }
}
