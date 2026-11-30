package org.example;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

public class PrimeNumbersTaskTest {

    @Test
    public void testCustomGenerator() {

        List<Integer> expected = Arrays.asList(
                2, 3, 5, 7, 11
        );

        List<Integer> actual =
                PrimeNumbersTask.generateCustom(5);

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void testStandardGenerator() {

        List<Integer> expected = Arrays.asList(
                2, 3, 5, 7, 11, 13, 17
        );

        List<Integer> actual =
                PrimeNumbersTask.generateStandard(7);

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void testCustomGeneratorNext() {

        PrimeNumbersTask.PrimeNumberGenerator generator =
                PrimeNumbersTask.createCustomGenerator();

        Assert.assertEquals(generator.next(), 2);
        Assert.assertEquals(generator.next(), 3);
        Assert.assertEquals(generator.next(), 5);
        Assert.assertEquals(generator.next(), 7);
    }

    @Test
    public void testStandardGeneratorNext() {

        var generator =
                PrimeNumbersTask.createStandardGenerator();

        Assert.assertEquals(generator.get(), Integer.valueOf(2));
        Assert.assertEquals(generator.get(), Integer.valueOf(3));
        Assert.assertEquals(generator.get(), Integer.valueOf(5));
        Assert.assertEquals(generator.get(), Integer.valueOf(7));
    }

    @Test
    public void testZeroNumbers() {

        Assert.assertTrue(
                PrimeNumbersTask.generateCustom(0).isEmpty()
        );
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeCountCustom() {

        PrimeNumbersTask.generateCustom(-1);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeCountStandard() {

        PrimeNumbersTask.generateStandard(-1);
    }
}
