package io.github.nikigakill.ledger;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccountRepositoryTest {

    private final AccountRepository repository = new AccountRepository();

    @Test
    void findsSavedAccountById() {
        Account account = new Account("ACC-1", Currency.USD);

        repository.save(account);

        Account found = repository.findById("ACC-1").orElseThrow();
        assertSame(account, found);
    }

    @Test
    void returnsEmptyForUnknownId() {
        Account account = new Account("ACC-1", Currency.USD);
        repository.save(account);

        Optional<Account> found = repository.findById("UNKNOWN");
        assertTrue(found.isEmpty());
    }
}
