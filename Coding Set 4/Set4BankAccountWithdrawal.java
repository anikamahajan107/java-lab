public class Set4BankAccountWithdrawal {
    static class InvalidWithdrawalException extends Exception {
        InvalidWithdrawalException(String message) { super(message); }
    }
    static class BankAccount {
        private final int accountNumber;
        private double balance;
        BankAccount(int accountNumber, double balance) {
            this.accountNumber = accountNumber; this.balance = balance;
        }
        public void withdraw(double amount) throws InvalidWithdrawalException {
            if (amount <= 0) throw new InvalidWithdrawalException("Amount must be greater than zero.");
            if (amount > balance) throw new InvalidWithdrawalException("Insufficient balance.");
            balance -= amount;
            System.out.printf("Withdrawal successful. Balance: %.2f%n", balance);
        }
        public int getAccountNumber() { return accountNumber; }
    }
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1001, 5000);
        double[] requests = { 1200, 6000, 0 };
        for (double amount : requests) {
            try {
                account.withdraw(amount);
            } catch (InvalidWithdrawalException exception) {
                System.out.println("Account " + account.getAccountNumber() + ": " + exception.getMessage());
            } finally {
                System.out.println("Withdrawal attempt completed.\n");
            }
        }
    }
}