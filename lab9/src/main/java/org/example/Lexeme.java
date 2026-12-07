package org.example;

public abstract class Lexeme {

    public abstract String getText();

    @Override
    public String toString() {
        return getText();
    }
}
