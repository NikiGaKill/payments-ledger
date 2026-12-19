package io.github.nikigakill.ledger;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest {

    private Account account;

    @BeforeEach
    void init() {
        account = new Account("ACC-1", Currency.USD);
    }

    @Test
    void startsWithZeroBalance() {
        assertEquals(usd("0"), account.getBalance());
    }

    @Test
    void increasesBalanceOnDeposit() {
        Money firstDeposit = usd("100.00");
        Money secondDeposit = usd("50.00");
        Money expected = usd("150.00");

        account.deposit(firstDeposit);
        account.deposit(secondDeposit);

        assertEquals(expected, account.getBalance());
    }

    @ParameterizedTest
    @CsvSource({
            "100.00, 30.00, 70.00",
            "100.00, 100.00, 0.00"
    })
    void decreasesBalanceOnWithdrawal(String depositAmount, String withdrawalAmount,
                                      String expectedAmount) {
        Money deposit = usd(depositAmount);
        Money withdrawal = usd(withdrawalAmount);
        Money expected = usd(expectedAmount);

        account.deposit(deposit);
        account.withdraw(withdrawal);

        assertEquals(expected, account.getBalance());
    }

    @Test
    void rejectsWithdrawalExceedingBalance() {
        Money deposit = usd("30.00");
        Money withdrawal = usd("50.00");

        account.deposit(deposit);

        assertThrows(InsufficientFundsException.class, () -> account.withdraw(withdrawal));
        assertEquals(deposit, account.getBalance());
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-30.00"})
    void rejectsNonPositiveDeposit(String amount) {
        Money deposit = usd(amount);

        assertThrows(IllegalArgumentException.class, () -> account.deposit(deposit));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-30.00"})
    void rejectsNonPositiveWithdrawal(String amount) {
        Money withdrawal = usd(amount);

        assertThrows(IllegalArgumentException.class, () -> account.withdraw(withdrawal));
    }

    @Test
    void rejectsDepositInDifferentCurrency() {
        Money deposit = jpy("30");

        assertThrows(CurrencyMismatchException.class, () -> account.deposit(deposit));
    }

    @Test
    void rejectsWithdrawalInDifferentCurrency() {
        Money deposit = usd("30.00");
        Money withdrawal = jpy("50");

        account.deposit(deposit);

        assertThrows(CurrencyMismatchException.class, () -> account.withdraw(withdrawal));
        assertEquals(deposit, account.getBalance());
    }

    @Test
    void treatsAccountsWithSameIdAsEqual() {
        Account sameAccount = new Account("ACC-1", Currency.USD);
        account.deposit(usd("100.00"));

        assertEquals(sameAccount, account);
        assertEquals(account.hashCode(), sameAccount.hashCode());
    }

    @Test
    void treatsAccountsWithDifferentIdAsNotEqual() {
        Account otherAccount = new Account("ACC-2", Currency.USD);

        assertNotEquals(otherAccount, account);
    }

    @Test
    @SuppressWarnings({"MisorderedAssertEqualsArguments", "AssertBetweenInconvertibleTypes"})
    void isNotEqualToNullOrOtherType() {
        assertNotEquals(account, null);
        assertNotEquals(account, "ACC-1");
    }

    private static Money usd(String amount) {
        return new Money(new BigDecimal(amount), Currency.USD);
    }

    private static Money jpy(String amount) {
        return new Money(new BigDecimal(amount), Currency.JPY);
    }
}
