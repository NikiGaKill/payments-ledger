package io.github.nikigakill.ledger;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransferServiceTest {
    private Account sender;
    private Account receiver;
    private TransferService transferService;

    @BeforeEach
    void init() {
        sender = new Account("ACC-1", Currency.USD);
        receiver = new Account("ACC-2", Currency.USD);

        Money initialBalance = usd("200.00");

        sender.deposit(initialBalance);

        transferService = new TransferService();
    }

    @Test
    void decreasesSendersBalanceAndIncreasesReceivers() {
        Money transferAmount = usd("70.00");
        Money expectedSenderBalance = usd("130.00");

        transferService.transfer(sender, receiver, transferAmount);

        assertEquals(expectedSenderBalance, sender.getBalance());
        assertEquals(transferAmount, receiver.getBalance());
    }

    private static Money usd(String amount) {
        return new Money(new BigDecimal(amount), Currency.USD);
    }
}
