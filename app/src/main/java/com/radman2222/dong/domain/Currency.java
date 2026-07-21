package com.radman2222.dong.domain;

import java.math.BigDecimal;

public enum Currency {

    USD("$", 2),
    IRT("T", 0);

    private final String symbol;
    private final int decimalPlaces;

    Currency(String symbol, int decimalPlaces) {
        this.symbol = symbol;
        this.decimalPlaces = decimalPlaces;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getDecimalPlaces() {
        return decimalPlaces;
    }

    public String format(BigDecimal amount) {
        return amount.setScale(decimalPlaces) + " " + symbol;
    }

    @Override
    public String toString() {
        return name();
    }
}