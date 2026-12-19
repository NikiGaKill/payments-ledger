package io.github.nikigakill.ledger;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record Money(BigDecimal amount, Currency currency) {

    public Money {
        Objects.requireNonNull(amount, "amount must not be null");
        Objects.requireNonNull(currency, "currency must not be null");

        try {
            amount = amount.setScale(currency.scale(), RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException(currency.name() + " amount must have at most " + currency.scale() +
                    " decimal places, but was: " + amount, e);
        }
    }

    public Money add(Money other) {

        requireSameCurrency(other);

        BigDecimal newAmount = this.amount.add(other.amount);
        return new Money(newAmount, this.currency);
    }

    public Money subtract(Money other) {

        requireSameCurrency(other);

        BigDecimal newAmount = this.amount.subtract(other.amount);
        return new Money(newAmount, this.currency);
    }

    public boolean isLessThan(Money other) {
        requireSameCurrency(other);
        return this.amount.compareTo(other.amount) < 0;
    }

    private void requireSameCurrency(Money other) {
        if (this.currency != other.currency) {
            throw new CurrencyMismatchException(this.currency, other.currency);
        }
    }
}
