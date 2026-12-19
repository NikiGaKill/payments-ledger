package io.github.nikigakill.ledger;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountTest {

    @Test
    void startsWithZeroBalance() {
        Account account = new Account("ACC-1", Currency.USD);

        assertEquals(new Money(BigDecimal.ZERO, Currency.USD), account.getBalance());
    }
}
