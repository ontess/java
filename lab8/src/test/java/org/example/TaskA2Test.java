package org.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TaskA2Test {

    @Test
    public void testStringFindLongest() {

        String text = "Привет!!!abc12345,xyz???";

        Assert.assertEquals(
                TaskA2.findWithString(text),
                "12345,"
        );
    }

    @Test
    public void testStreamFindLongest() {

        String text = "Привет!!!abc12345,xyz???";

        Assert.assertEquals(
                TaskA2.findWithStream(text),
                "12345,"
        );
    }

    @Test
    public void testFirstLongestSubstring() {

        String text = "А!!!Б???В";

        Assert.assertEquals(
                TaskA2.findWithString(text),
                "!!!"
        );
    }

    @Test
    public void testOnlyLetters() {

        Assert.assertEquals(
                TaskA2.findWithString("Привет"),
                ""
        );
    }

    @Test
    public void testOnlyNumbers() {

        Assert.assertEquals(
                TaskA2.findWithStream("123456"),
                "123456"
        );
    }

    @Test
    public void testEmptyString() {

        Assert.assertEquals(
                TaskA2.findWithString(""),
                ""
        );
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNullString() {

        TaskA2.findWithString(null);
    }
}
