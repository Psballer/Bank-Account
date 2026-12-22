import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts;
    private int nextAccountNumber = 1001;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public int getNumberOfAccounts() {
        return accounts.size();
    }

    public int register(String name, int defaultPin) {
        if (defaultPin < 1000 || defaultPin > 9999) {
            throw new IllegalArgumentException("Invalid PIN");
        }

        int accountNumber = nextAccountNumber++;
        Account account = new Account(accountNumber, defaultPin);
        accounts.add(account);

        return accountNumber;
    }

    private Account findAccount(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    public void deposit(int accountNumber, int amount) {
        Account account = findAccount(accountNumber);

        if (account != null) {
            account.deposit(amount);
        }
    }

    public void withdraw(int accountNumber, int amount, int pin) {
        Account account = findAccount(accountNumber);

        if (account != null && account.validatePin(pin)) {
            account.withdraw(amount);
        }
    }

    public int checkBalanceFor(int accountNumber, int pin) {
        Account account = findAccount(accountNumber);

        if (account != null && account.validatePin(pin)) {
            return account.getBalance();
        }

        throw new SecurityException("Invalid account number or PIN");
    }

    public void transfer(int sender, int receiver, int amount, int pin) {
        Account senderAccount = findAccount(sender);
        Account receiverAccount = findAccount(receiver);

        if (senderAccount == null || receiverAccount == null) {
            return;
        }

        if (!senderAccount.validatePin(pin)) {
            return;
        }

        if (senderAccount.withdraw(amount)) {
            receiverAccount.deposit(amount);
        }
    }
}