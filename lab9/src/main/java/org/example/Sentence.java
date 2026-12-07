
package org.example;

import java.util.ArrayList;
import java.util.List;

public class Sentence {

    private final String text;
    private final List<Lexeme> lexemes = new ArrayList<>();

    public Sentence(String text) {
        this.text = text;
        parseLexemes();
    }

    private void parseLexemes() {
        int i = 0;

        while (i < text.length()) {
            char current = text.charAt(i);

            if (Character.isWhitespace(current)) {
                i++;
                continue;
            }

            if (Character.isLetterOrDigit(current)) {
                StringBuilder word = new StringBuilder();

                while (i < text.length()
                        && Character.isLetterOrDigit(text.charAt(i))) {

                    word.append(text.charAt(i));
                    i++;
                }

                lexemes.add(new Word(word.toString()));
            } else {
                lexemes.add(new PunctuationMark(current));
                i++;
            }
        }
    }

    public int getWordCount() {
        int count = 0;

        for (Lexeme lexeme : lexemes) {
            if (lexeme instanceof Word) {
                count++;
            }
        }

        return count;
    }

    public List<Lexeme> getLexemes() {
        return new ArrayList<>(lexemes);
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return text;
    }
}
