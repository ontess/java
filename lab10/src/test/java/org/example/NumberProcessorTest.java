package org.example;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class NumberProcessorTest {

    private final NumberProcessor processor = new NumberProcessor();

    @Test
    public void testReadNumbersWithDifferentLocales() throws Exception {
        Path file = Files.createTempFile("numbers", ".txt");

        try {
            Files.write(file, List.of(
                    "ru-RU;12,5",
                    "en-US;10.25",
                    "de-DE;7,75",
                    "fr-FR;3,5"
            ));

            List<NumberRecord> numbers =
                    processor.readNumbers(file);

            Assert.assertEquals(numbers.size(), 4);
            Assert.assertEquals(numbers.get(0).getValue(), 12.5);
            Assert.assertEquals(numbers.get(1).getValue(), 10.25);
            Assert.assertEquals(numbers.get(2).getValue(), 7.75);
            Assert.assertEquals(numbers.get(3).getValue(), 3.5);

        } finally {
            Files.deleteIfExists(file);
        }
    }

    @Test
    public void testCalculateStatistics() throws Exception {
        Path file = Files.createTempFile("numbers", ".txt");

        try {
            Files.write(file, List.of(
                    "en-US;10.0",
                    "en-US;20.0",
                    "en-US;30.0"
            ));

            List<NumberRecord> numbers =
                    processor.readNumbers(file);

            NumberProcessor.Statistics statistics =
                    processor.calculate(numbers);

            Assert.assertEquals(statistics.sum(), 60.0);
            Assert.assertEquals(statistics.average(), 20.0);
            Assert.assertEquals(statistics.count(), 3);

        } finally {
            Files.deleteIfExists(file);
        }
    }

    @Test(
            expectedExceptions = InvalidNumberDataException.class
    )
        public void testIncorrectLocale() throws Exception {
            Path file = Files.createTempFile("numbers", ".txt");

            try {
                Files.write(file, List.of(
                        "123-invalid;10.5"
                ));

                processor.readNumbers(file);

            } finally {
                Files.deleteIfExists(file);
            }
        }

    @Test(
            expectedExceptions = InvalidNumberDataException.class
    )
    public void testIncorrectRecord() throws Exception {
        Path file = Files.createTempFile("numbers", ".txt");

        try {
            Files.write(file, List.of(
                    "en-US 10.5"
            ));

            processor.readNumbers(file);

        } finally {
            Files.deleteIfExists(file);
        }
    }

    @Test(
            expectedExceptions = InvalidNumberDataException.class
    )
    public void testIncorrectNumber() throws Exception {
        Path file = Files.createTempFile("numbers", ".txt");

        try {
            Files.write(file, List.of(
                    "en-US;hello"
            ));

            processor.readNumbers(file);

        } finally {
            Files.deleteIfExists(file);
        }
    }

    @Test(
            expectedExceptions = InvalidNumberDataException.class
    )
    public void testEmptyFile() throws Exception {
        Path file = Files.createTempFile("numbers", ".txt");

        try {
            Files.write(file, List.of());

            processor.readNumbers(file);

        } finally {
            Files.deleteIfExists(file);
        }
    }

    @Test(
            expectedExceptions = IOException.class
    )
    public void testFileNotFound() throws Exception {
        Path path = Path.of(
                "nonexistent-folder",
                "missing-file.txt"
        );

        processor.readNumbers(path);
    }

    @Test(
            expectedExceptions = InvalidNumberDataException.class
    )
    public void testNumberOutOfRange() throws Exception {
        Path file = Files.createTempFile("numbers", ".txt");

        try {
            Files.write(file, List.of(
                    "en-US;1.8E308"
            ));

            processor.readNumbers(file);

        } finally {
            Files.deleteIfExists(file);
        }
    }

    @Test(
            expectedExceptions = InvalidNumberDataException.class
    )
    public void testCalculateEmptyList() throws Exception {
        processor.calculate(List.of());
    }

    @Test(
            expectedExceptions = InvalidNumberDataException.class
    )
    public void testSumOverflow() throws Exception {
        Path file = Files.createTempFile("numbers", ".txt");

        try {
            Files.write(file, List.of(
                    "en-US;1.5E308",
                    "en-US;1.5E308"
            ));

            List<NumberRecord> numbers =
                    processor.readNumbers(file);

            processor.calculate(numbers);

        } finally {
            Files.deleteIfExists(file);
        }
    }
}
