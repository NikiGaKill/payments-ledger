package io.github.nikigakill.ledger;

public class TransferService {

    public void transfer(Account from, Account to, Money amount) {
        if (from.equals(to)) {
            throw new IllegalArgumentException("Cannot transfer to the same account: %s"
                    .formatted(from.getId()));
        }

        if (from.getCurrency() != to.getCurrency()) {
            throw new CurrencyMismatchException(from.getCurrency(), to.getCurrency());
        }

        from.withdraw(amount);
        to.deposit(amount);
    }
}
