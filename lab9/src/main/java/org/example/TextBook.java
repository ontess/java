package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TextBook {

    private final List<Paragraph> paragraphs = new ArrayList<>();

    public void addParagraph(Paragraph paragraph) {
        paragraphs.add(paragraph);
    }

    public List<Paragraph> getParagraphs() {
        return new ArrayList<>(paragraphs);
    }

    public List<Sentence> getSortedSentences() {
        List<Sentence> sentences = new ArrayList<>();

        for (Paragraph paragraph : paragraphs) {
            sentences.addAll(paragraph.getSentences());
        }

        sentences.sort(
                Comparator.comparingInt(Sentence::getWordCount)
        );

        return sentences;
    }
}
