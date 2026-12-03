package org.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TaskCTest {

    @Test
    public void testStringRemoveSubstring() {

        Assert.assertEquals(
                TaskC.removeWithString("abc123aXYZ"),
                "XYZ"
        );
    }

    @Test
    public void testStreamRemoveSubstring() {

        Assert.assertEquals(
                TaskC.removeWithStream("abc123aXYZ"),
                "XYZ"
        );
    }

    @Test
    public void testFirstLongestSubstring() {

        String text = "abca|defd";

        Assert.assertEquals(
                TaskC.removeWithString(text),
                "|defd"
        );
    }

    @Test
    public void testNoSuitableSubstring() {

        String text = "abcdef";

        Assert.assertEquals(
                TaskC.removeWithString(text),
                text
        );
    }

    @Test
    public void testStreamNoSuitableSubstring() {

        String text = "abcdef";

        Assert.assertEquals(
                TaskC.removeWithStream(text),
                text
        );
    }

    @Test
    public void testRemoveWholeString() {

        Assert.assertEquals(
                TaskC.removeWithStream("abcba"),
                ""
        );
    }

    @Test
    public void testEmptyString() {

        Assert.assertEquals(
                TaskC.removeWithString(""),
                ""
        );
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNullString() {

        TaskC.removeWithString(null);
    }
}
