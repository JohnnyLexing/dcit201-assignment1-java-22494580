// John Fofie JNR | 22494580 | Question 1
public class MoMoWallet {
    public static final double DAILY_LIMIT = 1000.0;

    private String phoneNumber;
    private String pin;
    private double balance;
    private int transactionCount;
    private double dailyTotal;

    public MoMoWallet(String phoneNumber, String pin) {
        this(phoneNumber, pin, 0.0);
    }

    public MoMoWallet(String phoneNumber, String pin, double initialBalance) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits");
        }
        if (initialBalance < 0.0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }

        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = initialBalance;
        this.transactionCount = 0;
        this.dailyTotal = 0.0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0.0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String suppliedPin) {
        if (!verifyPin(suppliedPin) || amount <= 0.0) {
            return false;
        }
        if (amount > balance || dailyTotal + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        dailyTotal += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet recipient, double amount, String suppliedPin) {
        if (recipient == null || recipient == this) {
            return false;
        }
        if (!verifyPin(suppliedPin) || amount <= 0.0) {
            return false;
        }
        if (amount > balance || dailyTotal + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        recipient.balance += amount;
        recipient.transactionCount++;
        dailyTotal += amount;
        transactionCount++;
        return true;
    }

    public double getBalance(String suppliedPin) {
        if (!verifyPin(suppliedPin)) {
            return -1.0;
        }
        return balance;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public double getDailyTotal() {
        return dailyTotal;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!verifyPin(oldPin) || !isValidPin(newPin)) {
            return false;
        }
        pin = newPin;
        return true;
    }

    public boolean verifyPin(String suppliedPin) {
        return suppliedPin != null && suppliedPin.equals(pin);
    }

    private boolean isValidPin(String candidate) {
        return candidate != null && candidate.matches("\\d{4}");
    }
}