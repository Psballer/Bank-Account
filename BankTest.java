import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    @Test
    public void testThatNewBank_HasNoCount() {

        Bank gtbBank = new Bank();

        assertEquals(0, gtbBank.getNumberOfAccounts());
    }

    @Test
    public void testThatAccountCreated_IsOne() {

        Bank UBABank = new Bank();

        UBABank.register("Enoch", 2005);

        assertEquals(1, UBABank.getNumberOfAccounts());
    }

    @Test
    public void testThatAccountBalance_IsZero() {

        Bank UBABank = new Bank();

        int accountNumber = UBABank.register("samuel", 2005);

        int balance = UBABank.checkBalanceFor(accountNumber, 2005);

        assertEquals(0, balance);
    }

    @Test
    public void testThatAccountIsCreated_5kIsDeposited_2kIsWithdraw_3kIsTheBalance() {

        Bank UBABank = new Bank();

        int accountNumber = UBABank.register("Enoch", 1234);

        UBABank.deposit(accountNumber, 5000);

        UBABank.withdraw(accountNumber, 2000, 1234);

        int balance = UBABank.checkBalanceFor(accountNumber, 1234);

        assertEquals(3000, balance);
    }

    @Test
    public void testThatTwoAccountHasBeenCreated_1kCanBeSent_ReceiverCanReceive1k_SenderBalanceReduce_ReceiverBalanceIncrease() {

        Bank UBABank = new Bank();

        int sender = UBABank.register("Enoch", 1234);

        int receiver = UBABank.register("Vision", 2006);

        UBABank.deposit(sender, 5000);

        UBABank.transfer(sender, receiver, 1000, 2005);

        int senderBalance = UBABank.checkBalanceFor(sender, 2005);

        int receiverBalance = UBABank.checkBalanceFor(receiver, 2006);

        assertEquals(4000, senderBalance);
        assertEquals(1000, receiverBalance);
    }

    @Test
    public void testThatIfUseSendMoneyWithWrongPinItShouldNotTransfer() {

        Bank UBABank = new Bank();

        int sender = UBABank.register("vision", 2005);

        int receiver = UBABank.register("Enocg", 2006);

        UBABank.deposit(sender, 5000);

        UBABank.transfer(sender, receiver, 1000, 1234);

        assertEquals(5000, UBABank.checkBalanceFor(sender, 2005));

        assertEquals(0, UBABank.checkBalanceFor(receiver, 2006));
    }
}