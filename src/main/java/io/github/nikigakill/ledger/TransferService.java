package io.github.nikigakill.ledger;

public class TransferService {

    public void transfer(Account from, Account to, Money amount) {
        from.withdraw(amount);
        to.deposit(amount);
    }
}
