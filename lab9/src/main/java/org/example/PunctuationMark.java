package org.example;

public class PunctuationMark extends Lexeme {

    private final Symbol symbol;

    public PunctuationMark(char value) {
        this.symbol = new Symbol(value);
    }

    @Override
    public String getText() {
        return symbol.toString();
    }
}
