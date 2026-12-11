
class BankAccount {

    int balance = 10000;

    synchronized void withdraw(int amount) {

        System.out.println(Thread.currentThread().getName()
            + " is trying to withdraw " + amount);

        if (balance >= amount) {
            balance = balance - amount;

            System.out.println("Withdrawal successful");
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class BankSynchronization {
    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        Thread t1 = new Thread(() -> account.withdraw(7000), "Thread 1");

        Thread t2 = new Thread(() -> account.withdraw(7000), "Thread 2");

        t1.start();
        t2.start();
    }
}
