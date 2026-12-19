package io.github.nikigakill.ledger;

import java.math.BigDecimal;

public class Account {
    private final String id;
    private final Currency currency;
    private Money balance;

    public Account(String id, Currency currency) {
        this.id = id;
        this.currency = currency;
        this.balance = new Money(BigDecimal.ZERO, currency);
    }

    public Money getBalance() {
        return balance;
    }

    public Currency getCurrency() {
        return currency;
    }

    public String getId() {
        return id;
    }

    public void deposit(Money money) {
        this.balance = balance.add(money);
    }

    public void withdraw(Money money) {
        if (this.balance.amount().compareTo(money.amount()) < 0) {
            throw new InsufficientFundsException(this.balance, money);
        }
        this.balance = balance.subtract(money);
    }
}
