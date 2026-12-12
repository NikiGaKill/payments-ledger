package io.github.nikigakill.ledger;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Money(BigDecimal amount, Currency currency) {

    public Money {
        try {
            amount = amount.setScale(currency.scale(), RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException(currency.name() + " amount must have at most " + currency.scale() +
                    " decimal places, but was: " + amount, e);
        }
    }
}
