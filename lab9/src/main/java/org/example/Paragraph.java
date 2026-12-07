package org.example;

import java.util.ArrayList;
import java.util.List;

public class Paragraph {

    private final List<Sentence> sentences = new ArrayList<>();

    public void addSentence(Sentence sentence) {
        sentences.add(sentence);
    }

    public List<Sentence> getSentences() {
        return new ArrayList<>(sentences);
    }
}
