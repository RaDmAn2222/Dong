package com.radman2222.dong.domain;

import java.math.BigDecimal;

public class Payment {

    private final Person debtor;
    private final Person creditor;
    private final BigDecimal amount;
    private final Currency currency;

    public Payment(Person debtor,
                   Person creditor,
                   BigDecimal amount,
                   Currency currency) {

        if (debtor == null)
            throw new IllegalArgumentException("Debtor cannot be null.");

        if (creditor == null)
            throw new IllegalArgumentException("Creditor cannot be null.");

        if (amount == null)
            throw new IllegalArgumentException("Amount cannot be null.");

        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Amount must be positive.");

        if (debtor.equals(creditor))
            throw new IllegalArgumentException("Debtor and creditor cannot be the same person.");

        if (currency == null)
            throw new IllegalArgumentException("Currency cannot be null.");

        this.debtor = debtor;
        this.creditor = creditor;
        this.amount = amount;
        this.currency = currency;
    }

    public Person getDebtor() {
        return debtor;
    }

    public Person getCreditor() {
        return creditor;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Currency getCurrency() {
        return currency;
    }

    @Override
    public String toString() {
        return debtor.getName()
                + " -> "
                + creditor.getName()
                + ": "
                + currency.format(amount);
    }
}