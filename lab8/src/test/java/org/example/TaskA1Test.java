package org.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TaskA1Test {

    @Test
    public void testStringRussianLetters() {

        String expected = "к   о   т \n12  16  20";

        Assert.assertEquals(
                TaskA1.processWithString("кот"),
                expected
        );
    }

    @Test
    public void testStreamRussianLetters() {

        String expected = "к   о   т \n12  16  20";

        Assert.assertEquals(
                TaskA1.processWithStream("кот"),
                expected
        );
    }

    @Test
    public void testEnglishLetters() {

        String expected = "a   b   c \n1   2   3 ";

        Assert.assertEquals(
                TaskA1.processWithString("abc"),
                expected
        );
    }

    @Test
    public void testLetterYo() {

        String expected = "ё   а \n7   1 ";

        Assert.assertEquals(
                TaskA1.processWithStream("ёа"),
                expected
        );
    }

    @Test
    public void testIgnoreNonLetters() {

        String expected = "к   о   т \n12  16  20";

        Assert.assertEquals(
                TaskA1.processWithString("к!о1т?"),
                expected
        );
    }

    @Test
    public void testEmptyString() {

        Assert.assertEquals(
                TaskA1.processWithString(""),
                "\n"
        );
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNullString() {

        TaskA1.processWithString(null);
    }
}
