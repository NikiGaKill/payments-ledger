package io.github.nikigakill.ledger;

public class TransferService {

    private final AccountRepository accountRepository;

    public TransferService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void transfer(String fromId, String toId, Money amount) {
        Account fromAccount = accountRepository.findById(fromId)
                .orElseThrow(() -> new AccountNotFoundException(fromId));
        Account toAccount = accountRepository.findById(toId)
                .orElseThrow(() -> new AccountNotFoundException(toId));

        executeTransfer(fromAccount, toAccount, amount);
    }

    private void executeTransfer(Account from, Account to, Money amount) {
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
