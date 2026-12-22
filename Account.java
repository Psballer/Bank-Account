public class Account {
    private int accountNumber;
    private int pin;
    private int balance;

    public Account(int accountNumber, int defaultPin) {
        this.accountNumber = accountNumber;
        this.pin = defaultPin;
        this.balance = 0;
    }

    public int getBalance() {
        return balance;
    }

    public int deposit(int amount) {
        if (amount > 0) {
            balance += amount;
        }
        return balance;
    }

    public boolean withdraw(int amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public boolean validatePin(int pin) {
        return this.pin == pin;
    }
}