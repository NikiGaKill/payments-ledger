package io.github.nikigakill.ledger;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MoneyTest {

    @Test
    void treatsSameAmountWithDifferentScaleAsEqual() {
        Money first = new Money(new BigDecimal("10.0"), Currency.USD);
        Money second = new Money(new BigDecimal("10.00"), Currency.USD);

        assertEquals(first, second);
    }
}
