public class Account {

    private String accountNumber;
    private String pin;
    private double balance;

    private int failedAttempts;
    private boolean locked;

    private double dailyWithdrawn;
    private static final double DAILY_LIMIT = 100000;

    public Account(String accountNumber, String pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;

        this.failedAttempts = 0;
        this.locked = false;
        this.dailyWithdrawn = 0;
    }

    public boolean validatePin(String enteredPin) {

        if (locked) {
            System.out.println("Account is locked due to multiple failed attempts.");
            return false;
        }

        if (pin.equals(enteredPin)) {
            failedAttempts = 0;
            return true;
        }

        failedAttempts++;

        System.out.println("Incorrect PIN. Attempts left: " + (3 - failedAttempts));

        if (failedAttempts >= 3) {
            locked = true;
            System.out.println("Account locked permanently due to 3 failed attempts.");
        }

        return false;
    }

    public boolean isLocked() {
        return locked;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return false;
        }

        if (dailyWithdrawn + amount > DAILY_LIMIT) {
            System.out.println("Daily withdrawal limit exceeded.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }

        balance -= amount;
        dailyWithdrawn += amount;
        return true;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}
