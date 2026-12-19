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

    @Test
    void increasesBalanceOnDeposit() {
        Account account = new Account("ACC-1", Currency.USD);
        Money firstDeposit = new Money(new BigDecimal("100.00"), Currency.USD);
        Money secondDeposit = new Money(new BigDecimal("50.00"), Currency.USD);
        Money expected = new Money(new BigDecimal("150.00"), Currency.USD);

        account.deposit(firstDeposit);
        account.deposit(secondDeposit);

        assertEquals(expected, account.getBalance());
    }
}
