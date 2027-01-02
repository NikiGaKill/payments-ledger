package io.github.nikigakill.ledger;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

public class AccountRepositoryTest {

    private final AccountRepository repository = new AccountRepository();

    @Test
    void findsSavedAccountById() {
        Account account = new Account("ACC-1", Currency.USD);

        repository.save(account);

        Account found = repository.findById("ACC-1").orElseThrow();
        assertSame(account, found);
    }

}
