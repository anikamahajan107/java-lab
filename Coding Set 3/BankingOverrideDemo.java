public class BankingOverrideDemo {
    static class Account {
        private final int accountNumber;
        private double balance;
        Account(int accountNumber, double openingBalance) {
            this.accountNumber = accountNumber; this.balance = openingBalance;
        }
        public double getBalance() { return balance; }
        public void deposit(double amount) { deposit(amount, "General deposit"); }
        public void deposit(double amount, String description) {
            if (amount <= 0) { System.out.println("Deposit must be positive."); return; }
            balance += amount;
            System.out.printf("%s: deposited %.2f%n", description, amount);
        }
        protected boolean withdrawWithinLimit(double amount, double limit) {
            if (amount <= 0 || amount > balance + limit) {
                System.out.println("Withdrawal rejected for account " + accountNumber);
                return false;
            }
            balance -= amount;
            return true;
        }
        public boolean withdraw(double amount) { return withdrawWithinLimit(amount, 0); }
        public double calculateInterest() { return 0.0; }
        public void display() {
            System.out.printf("Account %d balance: %.2f%n", accountNumber, balance);
        }
    }
    static class SavingsAccount extends Account {
        private static final double MINIMUM_BALANCE = 1000.0;
        SavingsAccount(int id, double balance) { super(id, balance); }
        @Override public boolean withdraw(double amount) {
            if (amount <= 0 || getBalance() - amount < MINIMUM_BALANCE) {
                System.out.println("Savings withdrawal rejected: minimum balance is 1000.");
                return false;
            }
            return super.withdraw(amount);
        }
        @Override public double calculateInterest() { return getBalance() * 0.04; }
    }
    static class CurrentAccount extends Account {
        private final double overdraftLimit;
        CurrentAccount(int id, double balance, double overdraftLimit) {
            super(id, balance); this.overdraftLimit = overdraftLimit;
        }
        @Override public boolean withdraw(double amount) {
            return withdrawWithinLimit(amount, overdraftLimit);
        }
    }
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingsAccount(201, 10000),
            new CurrentAccount(202, 5000, 2000)
        };
        accounts[0].deposit(500, "Cash deposit");
        accounts[0].withdraw(9500); // Rejected because it would breach the minimum.
        accounts[0].withdraw(2000);
        accounts[1].withdraw(6000); // Allowed using the overdraft limit.
        for (Account account : accounts) {
            account.display();
            System.out.printf("Interest: %.2f%n", account.calculateInterest());
        }
    }
}