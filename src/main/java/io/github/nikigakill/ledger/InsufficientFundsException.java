package io.github.nikigakill.ledger;

public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(Money balance, Money requested) {
        super("Insufficient funds: balance %s %s, requested %s %s"
                .formatted(balance.amount(), balance.currency().name(),
                        requested.amount(), requested.currency().name()));
    }
}
