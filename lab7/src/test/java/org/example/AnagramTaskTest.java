package org.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AnagramTaskTest {

    @Test
    public void testCustomAnagram() {
        Assert.assertTrue(
                AnagramTask.checkCustom("кот", "ток")
        );
    }

    @Test
    public void testCustomNotAnagram() {
        Assert.assertFalse(
                AnagramTask.checkCustom("мама", "папа")
        );
    }

    @Test
    public void testStandardAnagram() {
        Assert.assertTrue(
                AnagramTask.checkStandard("listen", "silent")
        );
    }

    @Test
    public void testStandardNotAnagram() {
        Assert.assertFalse(
                AnagramTask.checkStandard("hello", "world")
        );
    }

    @Test
    public void testDifferentLetterCase() {
        Assert.assertTrue(
                AnagramTask.checkCustom("Кот", "ТОК")
        );
    }

    @Test
    public void testNullWords() {
        Assert.assertFalse(
                AnagramTask.checkCustom(null, "кот")
        );
    }

    @Test
    public void testEmptyWords() {
        Assert.assertTrue(
                AnagramTask.checkStandard("", "")
        );
    }
}
