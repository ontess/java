package org.example;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.stream.Collectors;

public class TextParserTest {

    @Test
    public void testSortSentences() {
        String text = """
                Java is a language.
                It works.
                Programming requires daily practice.
                """;

        TextBook book = TextParser.parse(text);

        List<String> result = book.getSortedSentences()
                .stream()
                .map(Sentence::getText)
                .collect(Collectors.toList());

        Assert.assertEquals(
                result,
                List.of(
                        "It works.",
                        "Java is a language.",
                        "Programming requires daily practice."
                )
        );
    }

    @Test
    public void testWordCount() {
        Sentence sentence = new Sentence(
                "Java is a programming language!"
        );

        Assert.assertEquals(sentence.getWordCount(), 5);
    }

    @Test
    public void testParagraphs() {
        String text = """
                First sentence.
                Second sentence.

                Third sentence.
                """;

        TextBook book = TextParser.parse(text);

        Assert.assertEquals(book.getParagraphs().size(), 2);

        Assert.assertEquals(
                book.getSortedSentences().size(), 3
        );
    }

    @Test
    public void testSpacesAndTabs() {
        String text = "Java\t\tis    a   language.";

        TextBook book = TextParser.parse(text);

        Sentence sentence = book.getSortedSentences().get(0);

        Assert.assertEquals(
                sentence.getText(),
                "Java is a language."
        );

        Assert.assertEquals(sentence.getWordCount(), 4);
    }

    @Test
    public void testPunctuation() {
        Sentence sentence = new Sentence(
                "Hello, Java!"
        );

        Assert.assertEquals(sentence.getWordCount(), 2);
        Assert.assertEquals(sentence.getLexemes().size(), 4);
    }

    @Test
    public void testEmptyText() {
        TextBook book = TextParser.parse("");

        Assert.assertEquals(book.getSortedSentences().size(), 0);
        Assert.assertEquals(book.getParagraphs().size(), 0);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNullText() {
        TextParser.parse(null);
    }
}
