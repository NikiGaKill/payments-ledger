package io.github.nikigakill.ledger;

public class CurrencyMismatchException extends RuntimeException {
    public CurrencyMismatchException(Currency first, Currency second) {
        super("Currency mismatch: %s and %s"
                .formatted(first.name(), second.name()));
    }
}
