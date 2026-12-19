package io.github.nikigakill.ledger;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MoneyTest {

    @ParameterizedTest
    @ValueSource(strings = {"10", "10.0", "10.000"})
    void treatsSameAmountWithDifferentScaleAsEqual(String amount) {
        Money expected = new Money(new BigDecimal("10.00"), Currency.USD);
        Money actual = new Money(new BigDecimal(amount), Currency.USD);

        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @CsvSource({
            "USD, 10.005",
            "JPY, 10.5"
    })
    void rejectsAmountWithMoreDecimalPlacesThanCurrencyAllows(Currency currency, String amount) {
        assertThrows(IllegalArgumentException.class, () -> new Money(new BigDecimal(amount), currency));
    }

    @Test
    void rejectsNullAmount() {
        NullPointerException npe = assertThrows(NullPointerException.class, () -> new Money(null, Currency.USD));
        assertEquals("amount must not be null", npe.getMessage());
    }

    @Test
    void rejectsNullCurrency() {
        NullPointerException npe = assertThrows(NullPointerException.class, () -> new Money(new BigDecimal("10.00"), null));
        assertEquals("currency must not be null", npe.getMessage());
    }

    @Test
    void addsMoneyInSameCurrency() {
        Money first = new Money(new BigDecimal("10.45"), Currency.USD);
        Money second = new Money(new BigDecimal("10.54"), Currency.USD);

        Money expected = new Money(new BigDecimal("20.99"), Currency.USD);
        assertEquals(expected, first.add(second));
    }

    @Test
    void rejectsAddingMoneyInDifferentCurrencies() {
        Money first = new Money(new BigDecimal("10.45"), Currency.USD);
        Money second = new Money(new BigDecimal("10"), Currency.JPY);

        assertThrows(CurrencyMismatchException.class, () -> first.add(second));
    }

    @Test
    void subtractsMoneyInSameCurrency() {
        Money first = new Money(new BigDecimal("5"), Currency.USD);
        Money second = new Money(new BigDecimal("15"), Currency.USD);

        Money expected = new Money(new BigDecimal("-10"), Currency.USD);
        assertEquals(expected, first.subtract(second));
    }

    @Test
    void rejectsSubtractingMoneyInDifferentCurrencies() {
        Money first = new Money(new BigDecimal("5"), Currency.USD);
        Money second = new Money(new BigDecimal("15"), Currency.JPY);

        assertThrows(CurrencyMismatchException.class, () -> first.subtract(second));
    }

    @ParameterizedTest
    @CsvSource({
            "30.00, 50.00, true",
            "70.00, 40.00, false",
            "50.00, 50.00, false"
    })
    void comparesMoneyInSameCurrency(String firstAmount, String secondAmount, boolean expected) {
        Money first = new Money(new BigDecimal(firstAmount), Currency.USD);
        Money second = new Money(new BigDecimal(secondAmount), Currency.USD);

        assertEquals(expected, first.isLessThan(second));
    }

    @Test
    void rejectsComparingMoneyInDifferentCurrencies() {
        Money first = new Money(new BigDecimal("5"), Currency.USD);
        Money second = new Money(new BigDecimal("15"), Currency.JPY);

        assertThrows(CurrencyMismatchException.class, () -> first.isLessThan(second));
    }
}
