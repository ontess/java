package org.example;

import java.util.Locale;

public class NumberRecord {

    private final double value;

    public NumberRecord(
            Locale locale,
            String originalValue,
            double value
    ) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }
}
