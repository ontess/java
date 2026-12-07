package org.example;

import java.util.ArrayList;
import java.util.List;

public class TextParser {

    public static TextBook parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Текст не может быть null");
        }

        TextBook book = new TextBook();

        String normalized = normalizeText(text);

        String[] lines = normalized.split("\n");

        StringBuilder paragraphText = new StringBuilder();

        for (String line : lines) {
            if (line.isBlank()) {
                addParagraph(book, paragraphText);
            } else {
                if (!paragraphText.isEmpty()) {
                    paragraphText.append(" ");
                }

                paragraphText.append(line);
            }
        }

        addParagraph(book, paragraphText);

        return book;
    }

    private static String normalizeText(String text) {
        String[] lines = text
                .replace("\r\n", "\n")
                .replace('\r', '\n')
                .replace('\t', ' ')
                .split("\n");

        List<String> normalizedLines = new ArrayList<>();

        for (String line : lines) {
            line = line.replaceAll(" +", " ").trim();
            normalizedLines.add(line);
        }

        return String.join("\n", normalizedLines);
    }

    private static void addParagraph(
            TextBook book,
            StringBuilder paragraphText
    ) {
        if (paragraphText.isEmpty()) {
            return;
        }

        Paragraph paragraph = new Paragraph();

        String[] sentences = paragraphText.toString()
                .split("(?<=[.!?])\\s+");

        for (String sentenceText : sentences) {
            sentenceText = sentenceText.trim();

            if (!sentenceText.isEmpty()) {
                paragraph.addSentence(new Sentence(sentenceText));
            }
        }

        book.addParagraph(paragraph);
        paragraphText.setLength(0);
    }
}
