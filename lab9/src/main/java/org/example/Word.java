
package org.example;

import java.util.ArrayList;
import java.util.List;

public class Word extends Lexeme {

    private final List<Symbol> symbols = new ArrayList<>();

    public Word(String text) {
        for (char character : text.toCharArray()) {
            symbols.add(new Symbol(character));
        }
    }

    @Override
    public String getText() {
        StringBuilder result = new StringBuilder();

        for (Symbol symbol : symbols) {
            result.append(symbol.getValue());
        }

        return result.toString();
    }

    public int getLength() {
        return symbols.size();
    }
}
