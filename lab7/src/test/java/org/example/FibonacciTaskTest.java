package org.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FibonacciTaskTest {

    @Test
    public void testCustomFibonacci() {
        Assert.assertTrue(
                FibonacciTask.checkCustom(13)
        );
    }

    @Test
    public void testCustomNotFibonacci() {
        Assert.assertFalse(
                FibonacciTask.checkCustom(10)
        );
    }

    @Test
    public void testStandardFibonacci() {
        Assert.assertTrue(
                FibonacciTask.checkStandard(21)
        );
    }

    @Test
    public void testStandardNotFibonacci() {
        Assert.assertFalse(
                FibonacciTask.checkStandard(15)
        );
    }

    @Test
    public void testZero() {
        Assert.assertTrue(
                FibonacciTask.checkCustom(0)
        );
    }

    @Test
    public void testOne() {
        Assert.assertTrue(
                FibonacciTask.checkStandard(1)
        );
    }

    @Test
    public void testNegativeNumber() {
        Assert.assertFalse(
                FibonacciTask.checkCustom(-5)
        );
    }

    @Test
    public void testLargeFibonacciNumber() {
        Assert.assertTrue(
                FibonacciTask.checkStandard(1836311903)
        );
    }
}
