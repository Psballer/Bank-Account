import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AccountTest {

    @Test
    public void testThatTheBalanceIsZero() {
        Account account = new Account(1001, 1234);

        Assertions.assertEquals(0, account.getBalance());
    }

    @Test
    public void testThatWhen5000IsDepositedBalanceIs5000() {
        Account account = new Account(1001, 1234);

        account.deposit(5000);

        Assertions.assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatWithdrawing3000From5000Leaves2000() {
        Account account = new Account(1001, 1234);
        account.deposit(5000);

        boolean withdrawalSucceeded = account.withdraw(3000);

        Assertions.assertTrue(withdrawalSucceeded);
        Assertions.assertEquals(2000, account.getBalance());
    }

    @Test
    public void testThatWithdrawingMoreThanTheBalanceFails() {
        Account account = new Account(1001, 1234);
        account.deposit(4000);

        boolean withdrawalSucceeded = account.withdraw(5000);

        Assertions.assertFalse(withdrawalSucceeded);
        Assertions.assertEquals(4000, account.getBalance());
    }

    @Test
    public void testThatWithdrawingTheFullBalanceLeavesZero() {
        Account account = new Account(1001, 1234);
        account.deposit(4000);

        boolean withdrawalSucceeded = account.withdraw(4000);

        Assertions.assertTrue(withdrawalSucceeded);
        Assertions.assertEquals(0, account.getBalance());
    }
}