import java.math.BigDecimal;

public class BankAccount {
    private final int accountNumber;
    private final String accountHolder;
    private BigDecimal balance;

    public BankAccount(int accountNumber, String accountHolder) {
        this(accountNumber, accountHolder, BigDecimal.ZERO);
    }

    public BankAccount(int accountNumber, String accountHolder, BigDecimal openingBalance) {
        if (openingBalance == null || openingBalance.signum() < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = openingBalance;
    }

    public boolean deposit(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            System.out.println("Deposit amount must be positive.");
            return false;
        }
        balance = balance.add(amount);
        return true;
    }

    public boolean withdraw(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return false;
        }
        if (amount.compareTo(balance) > 0) {
            System.out.println("Withdrawal rejected: insufficient balance.");
            return false;
        }
        balance = balance.subtract(amount);
        return true;
    }

    public void displayBalance() {
        System.out.println("Account " + accountNumber + " (" + accountHolder
                + ") balance: " + balance.setScale(2, java.math.RoundingMode.HALF_UP));
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(1001, "Aamir");
        BankAccount a2 = new BankAccount(1002, "Sara", new BigDecimal("5000.00"));
        a1.deposit(new BigDecimal("2000.00"));
        a2.withdraw(new BigDecimal("1500.00"));
        a1.displayBalance();
        a2.displayBalance();
    }
}