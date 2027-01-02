package io.github.nikigakill.ledger;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TransferServiceTest {
    private Account sender;
    private Account receiver;
    private TransferService transferService;
    private AccountRepository accountRepository;

    @BeforeEach
    void init() {
        sender = new Account("ACC-1", Currency.USD);
        receiver = new Account("ACC-2", Currency.USD);

        Money initialBalance = usd("200.00");

        sender.deposit(initialBalance);

        accountRepository = new AccountRepository();
        accountRepository.save(sender);
        accountRepository.save(receiver);
        transferService = new TransferService(accountRepository);
    }

    @Test
    void decreasesSendersBalanceAndIncreasesReceivers() {
        Money transferAmount = usd("70.00");
        Money expectedSenderBalance = usd("130.00");

        transferService.transfer(sender, receiver, transferAmount);

        assertEquals(expectedSenderBalance, sender.getBalance());
        assertEquals(transferAmount, receiver.getBalance());
    }

    @Test
    void rejectsTransferExceedingBalance() {
        Money transferAmount = usd("210.00");
        Money expectedSenderBalance = usd("200.00");
        Money expectedReceiverBalance = usd("0.00");

        assertThrows(InsufficientFundsException.class,
                () -> transferService.transfer(sender, receiver, transferAmount));

        assertEquals(expectedSenderBalance, sender.getBalance());
        assertEquals(expectedReceiverBalance, receiver.getBalance());
    }

    @Test
    void rejectsTransferToTheSameAccount() {
        Money transferAmount = usd("70.00");
        Money expectedSenderBalance = usd("200.00");
        Account senderDuplicate = new Account("ACC-1", Currency.USD);

        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer(sender, senderDuplicate, transferAmount));

        assertEquals(expectedSenderBalance, sender.getBalance());
    }

    @Test
    void rejectsTransferToAccountInDifferentCurrency() {
        Money transferAmount = usd("70.00");
        Money expectedSenderBalance = usd("200.00");
        Account jpyReceiver = new Account("ACC-3", Currency.JPY);
        Money expectedJpyReceiverBalance = jpy("0");

        assertThrows(CurrencyMismatchException.class,
                () -> transferService.transfer(sender, jpyReceiver, transferAmount));

        assertEquals(expectedSenderBalance, sender.getBalance());
        assertEquals(expectedJpyReceiverBalance, jpyReceiver.getBalance());
    }

    @Test
    void rejectsTransferWithAmountInDifferentCurrency() {
        Money transferAmountInJpy = jpy("70");
        Money expectedSenderBalance = usd("200.00");
        Money expectedReceiverBalance = usd("0.00");

        assertThrows(CurrencyMismatchException.class,
                () -> transferService.transfer(sender, receiver, transferAmountInJpy));

        assertEquals(expectedSenderBalance, sender.getBalance());
        assertEquals(expectedReceiverBalance, receiver.getBalance());
    }

    @Test
    void transferByIdChangesBothBalances() {
        Money transferAmount = usd("70.00");
        Money expectedSenderBalance = usd("130.00");

        transferService.transfer(sender.getId(), receiver.getId(), transferAmount);

        assertEquals(expectedSenderBalance, sender.getBalance());
        assertEquals(transferAmount, receiver.getBalance());
    }

    @Test
    void rejectsTransferFromUnknownAccount() {
        Money transferAmount = usd("70.00");
        Money expectedReceiverBalance = usd("0.00");

        AccountNotFoundException exception = assertThrows(AccountNotFoundException.class,
                () -> transferService.transfer("UNKNOWN", receiver.getId(), transferAmount));

        assertEquals("Account not found with id: UNKNOWN", exception.getMessage());

        assertEquals(expectedReceiverBalance, receiver.getBalance());
    }

    @Test
    void rejectsTransferToUnknownAccount() {
        Money transferAmount = usd("70.00");
        Money expectedSenderBalance = usd("200.00");

        AccountNotFoundException exception = assertThrows(AccountNotFoundException.class,
                () -> transferService.transfer(sender.getId(),"UNKNOWN", transferAmount));

        assertEquals("Account not found with id: UNKNOWN", exception.getMessage());

        assertEquals(expectedSenderBalance, sender.getBalance());
    }

    private static Money usd(String amount) {
        return new Money(new BigDecimal(amount), Currency.USD);
    }

    private static Money jpy(String amount) {
        return new Money(new BigDecimal(amount), Currency.JPY);
    }
}
